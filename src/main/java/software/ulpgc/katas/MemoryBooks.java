package software.ulpgc.katas;

import java.util.List;

public class MemoryBooks implements BookRepository {
    private final List<Book> books;
    public MemoryBooks(List<Book> books) { this.books = List.copyOf(books); }
    public List<Book> publishedSince(int year) {
        return books.stream().filter(b -> b.year() >= year)
                .sorted(java.util.Comparator.comparingInt(Book::id)).toList();
    }
}
