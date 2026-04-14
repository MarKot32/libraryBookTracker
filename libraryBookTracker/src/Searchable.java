import java.util.ArrayList;

public interface Searchable {
    Book searchByTitle(String title);
    ArrayList<Book> searchByAuthor(String author);
    Book searchByISBN(String isbn);
}
