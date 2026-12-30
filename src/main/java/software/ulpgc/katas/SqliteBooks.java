package software.ulpgc.katas;

import java.io.IOException;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

public class SqliteBooks implements BookRepository {
    private final Path database;
    public SqliteBooks(Path database) { this.database = database.toAbsolutePath(); }
    public List<Book> publishedSince(int year) throws IOException {
        if (!Files.isRegularFile(database)) throw new IOException("Base de datos inexistente: " + database.getFileName());
        String url = "jdbc:sqlite:" + database.toUri() + "?mode=ro";
        try (Connection connection = DriverManager.getConnection(url);
             PreparedStatement query = connection.prepareStatement(
                     "SELECT id, title, year FROM books WHERE year >= ? ORDER BY id")) {
            query.setInt(1, year);
            try (ResultSet rows = query.executeQuery()) {
                List<Book> books = new ArrayList<>();
                while (rows.next()) books.add(new Book(rows.getInt("id"), rows.getString("title"), rows.getInt("year")));
                return List.copyOf(books);
            }
        } catch (SQLException e) { throw new IOException("No se pudo consultar SQLite", e); }
    }
}
