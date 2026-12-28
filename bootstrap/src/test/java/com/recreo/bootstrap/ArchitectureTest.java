package com.recreo.bootstrap;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.recreo.domain.mechanic.Mecanique;
import com.recreo.domain.mechanic.Question;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import java.util.Arrays;
import java.util.function.Function;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/** Règles d'ADR-0001, appliquées à {@code com.recreo} et prouvées sur les classes fautives de {@code fautif}. */
class ArchitectureTest {

    /** Une mécanique porte sa famille (DEC-0002) : une question sans mécanique n'en a pas. */
    static final ArchCondition<JavaClass> ETRE_JOUEE_PAR_UNE_MECANIQUE =
            new ArchCondition<>("être jouée par une mécanique") {
                @Override
                public void check(JavaClass classe, ConditionEvents evenements) {
                    boolean jouee = Arrays.stream(Mecanique.values())
                            .anyMatch(mecanique -> classe.isEquivalentTo(mecanique.question()));
                    evenements.add(new SimpleConditionEvent(classe, jouee,
                            classe.getName() + (jouee ? " est" : " n'est pas") + " dans Mecanique"));
                }
            };

    enum Regle {
        TOUTE_CLASSE_EST_DANS_UNE_COUCHE("ClasseSansCouche", r -> classes()
                .should().resideInAnyPackage(r + ".domain..", r + ".application..", r + ".adapters..", r + ".bootstrap..")),

        DOMAIN_NE_CONNAIT_QUE_JAVA("DomaineAvecSpring", r -> classes()
                .that().resideInAPackage(r + ".domain..")
                .should().onlyDependOnClassesThat().resideInAnyPackage(r + ".domain..", "java..")),

        APPLICATION_NE_CONNAIT_QUE_DOMAIN("ApplicationQuiVoitUnAdapter", r -> classes()
                .that().resideInAPackage(r + ".application..")
                .should().onlyDependOnClassesThat()
                .resideInAnyPackage(r + ".application..", r + ".domain..", "java..")),

        ADAPTERS_IGNORENT_BOOTSTRAP("AdapterQuiVoitBootstrap", r -> noClasses()
                .that().resideInAPackage(r + ".adapters..")
                .should().dependOnClassesThat().resideInAPackage(r + ".bootstrap..")),

        ADAPTERS_S_IGNORENT_ENTRE_EUX("AdapterQuiVoitUnAutreAdapter", r -> slices()
                .matching(r + ".adapters.(*)..")
                .should().notDependOnEachOther()),

        SPRING_SEULEMENT_DANS_ADAPTERS_ET_BOOTSTRAP("DomaineAvecSpring", r -> noClasses()
                .that().resideOutsideOfPackages(r + ".adapters..", r + ".bootstrap..")
                .should().dependOnClassesThat().resideInAPackage("org.springframework..")),

        MECANIQUE_IGNORE_LE_CONTENU("MecaniqueQuiVoitUnContenu", r -> noClasses()
                .that().resideInAPackage(r + ".domain.mechanic..")
                .should().dependOnClassesThat().resideInAPackage(r + ".domain.content..")),

        TOUTE_QUESTION_A_UNE_FAMILLE("QuestionSansFamille", r -> classes()
                .that().resideInAPackage(r + "..").and().implement(Question.class)
                .should(ETRE_JOUEE_PAR_UNE_MECANIQUE));

        final String classeFautive;
        final Function<String, ArchRule> pourRacine;

        Regle(String classeFautive, Function<String, ArchRule> pourRacine) {
            this.classeFautive = classeFautive;
            this.pourRacine = pourRacine;
        }
    }

    static final JavaClasses RECREO = new ClassFileImporter()
            .withImportOption(new ImportOption.DoNotIncludeTests())
            .importPackages("com.recreo");

    static final JavaClasses FAUTIF = new ClassFileImporter().importPackages("fautif");

    @ParameterizedTest
    @EnumSource
    void recreoRespecteLaRegle(Regle regle) {
        regle.pourRacine.apply("com.recreo").check(RECREO);
    }

    @ParameterizedTest
    @EnumSource
    void laRegleRefuseUneClasseFautive(Regle regle) {
        var rapport = regle.pourRacine.apply("fautif").evaluate(FAUTIF).getFailureReport().toString();
        assertTrue(rapport.contains(regle.classeFautive), rapport);
    }
}
