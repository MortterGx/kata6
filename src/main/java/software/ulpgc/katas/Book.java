package software.ulpgc.katas;

public record Book(int id, String title, int year) {
    public Book {
        if (id <= 0 || title == null || title.isBlank() || year < 1)
            throw new IllegalArgumentException("Libro inválido");
    }
}
