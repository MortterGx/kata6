package software.ulpgc.katas;

import java.io.IOException;
import java.util.List;

public interface BookRepository {
    List<Book> publishedSince(int year) throws IOException;
}
