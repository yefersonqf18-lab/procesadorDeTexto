package edu.proyecto.texto.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/** db/schema.sql (entregable en la raíz) debe ser idéntico al que usa la aplicación. */
class SchemaSyncTest {

    @Test
    void elEsquemaDeLaRaizCoincideConElDelModulo() throws Exception {
        Path root = Path.of("..", "db", "schema.sql");
        Path module = Path.of("src", "main", "resources", "db", "schema.sql");
        if (!Files.exists(root) || !Files.exists(module)) return; // otro directorio de trabajo
        assertEquals(Files.readString(module).replace("\r\n", "\n"), Files.readString(root).replace("\r\n", "\n"));
    }
}
