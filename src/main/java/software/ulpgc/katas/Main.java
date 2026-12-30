package software.ulpgc.katas;

import java.nio.file.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Path database = Path.of(args.length > 0 ? args[0] : "kata6.db");
        try {
            if (!Files.exists(database)) DatabaseSetup.create(database);
            int year = args.length > 1 ? Integer.parseInt(args[1]) : 2000;
            System.out.print(new BookReport(new SqliteBooks(database)).since(year));
        } catch (IOException | NumberFormatException e) {
            System.err.println("No se pudo generar el informe: " + e.getMessage());
        }
    }
}
