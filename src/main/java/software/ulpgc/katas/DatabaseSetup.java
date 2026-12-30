package software.ulpgc.katas;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.sql.*;

public class DatabaseSetup {
    public static void create(Path path) throws IOException {
        if (Files.exists(path)) throw new IOException("La base ya existe");
        try (InputStream input = DatabaseSetup.class.getResourceAsStream("/schema.sql")) {
            if (input == null) throw new IOException("Falta schema.sql");
            String sql = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + path.toAbsolutePath());
                 Statement statement = connection.createStatement()) {
                for (String part : sql.split(";")) if (!part.isBlank()) statement.execute(part);
            }
        } catch (SQLException e) { throw new IOException("No se pudo crear SQLite", e); }
    }
}
