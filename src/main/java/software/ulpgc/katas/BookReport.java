package software.ulpgc.katas;

import java.io.IOException;

public class BookReport {
    private final BookRepository repository;
    public BookReport(BookRepository repository) { this.repository = repository; }
    public String since(int year) throws IOException {
        var books = repository.publishedSince(year);
        StringBuilder text = new StringBuilder("Libros desde " + year + ": " + books.size() + "\n");
        for (Book book : books) text.append(book.title()).append(" (").append(book.year()).append(")\n");
        return text.toString();
    }
}
