package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.io.TempDir;

class SqliteBooksTest {
    @TempDir Path temp;
    @Test void matchesMemoryAdapter() throws Exception {
        Path path = temp.resolve("books.db");
        DatabaseSetup.create(path);
        var sqlite = new SqliteBooks(path);
        var memory = new MemoryBooks(List.of(new Book(1, "Dune", 1965),
                new Book(2, "La carretera", 2006), new Book(3, "Piranesi", 2020)));
        assertEquals(memory.publishedSince(2000), sqlite.publishedSince(2000));
        assertEquals(memory.publishedSince(1900), sqlite.publishedSince(1900));
    }
    @Test void reportsMissingDatabase() {
        assertThrows(IOException.class, () -> new SqliteBooks(temp.resolve("missing.db")).publishedSince(2000));
    }
}
