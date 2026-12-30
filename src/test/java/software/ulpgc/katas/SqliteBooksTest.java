package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SqliteBooksTest {
    @TempDir
    Path temp;

    @Test
    void matchesMemoryAdapter() throws Exception {
        Path path = temp.resolve("books.db");
        DatabaseSetup.create(path);
        var sqlite = new SqliteBooks(path);
        var memory = new MemoryBooks(List.of(
                new Book(1, "Dune", 1965),
                new Book(2, "La carretera", 2006),
                new Book(3, "Piranesi", 2020)));
        assertEquals(memory.publishedSince(2000), sqlite.publishedSince(2000));
        assertEquals(memory.publishedSince(1900), sqlite.publishedSince(1900));
    }

    @Test
    void returnsEmptyListWhenNoBooksMatchFilter() throws Exception {
        Path path = temp.resolve("books.db");
        DatabaseSetup.create(path);
        var sqlite = new SqliteBooks(path);
        assertTrue(sqlite.publishedSince(3000).isEmpty());
    }

    @Test
    void reportsMissingDatabase() {
        assertThrows(IOException.class, () -> new SqliteBooks(temp.resolve("missing.db")).publishedSince(2000));
    }

    @Test
    void reportsCorruptDatabaseFile() throws Exception {
        Path corrupt = temp.resolve("corrupt.db");
        java.nio.file.Files.writeString(corrupt, "not a sqlite database");
        assertThrows(IOException.class, () -> new SqliteBooks(corrupt).publishedSince(2000));
    }
}
