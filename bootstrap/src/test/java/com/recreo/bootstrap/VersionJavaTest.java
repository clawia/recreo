package com.recreo.bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.DataInputStream;
import java.io.IOException;
import org.junit.jupiter.api.Test;

class VersionJavaTest {

    @Test
    void lesTestsTournentSurJava25() {
        System.out.println("java.version de la JVM de test : " + System.getProperty("java.version"));
        assertEquals(25, Runtime.version().feature());
    }

    @Test
    void leCodeEstCompilePourJava25() throws IOException {
        try (var classe = new DataInputStream(RecreoApplication.class.getResourceAsStream("RecreoApplication.class"))) {
            classe.skipNBytes(6);
            assertEquals(69, classe.readUnsignedShort());
        }
    }
}
