package com.recreo.bootstrap;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Function;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/** Règles d'ADR-0001, appliquées à {@code com.recreo} et prouvées sur les classes fautives de {@code fautif}. */
class ArchitectureTest {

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
                .should().dependOnClassesThat().resideInAPackage(r + ".domain.content.."));

        final String classeFautive;
        final Function<String, ArchRule> pourRacine;

        Regle(String classeFautive, Function<String, ArchRule> pourRacine) {
            this.classeFautive = classeFautive;
            this.pourRacine = pourRacine;
        }
    }

    /** Règles qui ne gardent encore aucune classe. Le test échoue dès qu'une classe arrive : retirer alors la règle d'ici. */
    static final Set<Regle> SANS_CLASSE_A_GARDER = EnumSet.of(
            Regle.DOMAIN_NE_CONNAIT_QUE_JAVA,
            Regle.APPLICATION_NE_CONNAIT_QUE_DOMAIN,
            Regle.SPRING_SEULEMENT_DANS_ADAPTERS_ET_BOOTSTRAP,
            Regle.MECANIQUE_IGNORE_LE_CONTENU);

    static final JavaClasses RECREO = new ClassFileImporter()
            .withImportOption(new ImportOption.DoNotIncludeTests())
            .importPackages("com.recreo");

    static final JavaClasses FAUTIF = new ClassFileImporter().importPackages("fautif");

    @ParameterizedTest
    @EnumSource
    void recreoRespecteLaRegle(Regle regle) {
        ArchRule surRecreo = regle.pourRacine.apply("com.recreo");
        if (SANS_CLASSE_A_GARDER.contains(regle)) {
            var erreur = assertThrows(AssertionError.class, () -> surRecreo.check(RECREO),
                    regle + " garde maintenant des classes : la retirer de SANS_CLASSE_A_GARDER");
            assertTrue(erreur.getMessage().contains("failed to check any classes"), erreur::getMessage);
        } else {
            surRecreo.check(RECREO);
        }
    }

    @ParameterizedTest
    @EnumSource
    void laRegleRefuseUneClasseFautive(Regle regle) {
        var rapport = regle.pourRacine.apply("fautif").evaluate(FAUTIF).getFailureReport().toString();
        assertTrue(rapport.contains(regle.classeFautive), rapport);
    }
}
