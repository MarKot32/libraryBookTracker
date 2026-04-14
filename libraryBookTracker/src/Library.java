import java.util.ArrayList;
import java.io.*;
public class Library implements Searchable{

    Storage<Book> books = new Storage<>();

    public Library() {
        this.books = new Storage<>();
    }

    public void addBook(Book book) {
        if (searchByISBN(book.getIsbn()) != null){
            System.out.println("A book with this ISBN already exists.");
        } else {
            books.add(book);
        }
    }
    public Book searchByTitle(String title) {
        for (Book book : books.getAll()) {
            if (book.getTitle().equals(title)){
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> searchByAuthor(String author) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book book : books.getAll()) {
            if (book.getAuthor().equals(author)){
                result.add(book);
            }
        }
        return result;
    }

    public Book searchByISBN(String ISBN) {
        for (Book book : books.getAll()) {
            if (book.getIsbn().equals(ISBN)){
                return book;
            }
        }
        return null;
    }

    public void borrowBook(String title, String borrowerName) throws BookNotFoundException, BookAlreadyBorrowedException {
       Book book = searchByTitle(title);
       if (book == null) {
           throw new BookNotFoundException("Book not found: " + title);
       } else if (book.getBorrowed()){
          throw new BookAlreadyBorrowedException("Book already borrowed: " + title);
       } else {
           book.borrowBook(borrowerName);
           System.out.println("You have borrowed the book");
       }
    }
    public void returnBook(String title) throws BookNotFoundException, BookNotBorrowedException {
        Book book = searchByTitle(title);
        if (book == null) {
            throw new BookNotFoundException("Book not found: " + title);
        } else if (book.getBorrowed()){
            book.returnBook();
            System.out.println("You have returned the book");
        } else {
            throw new BookNotBorrowedException("Book not borrowed: " + title);
        }
    }

    public void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
        } else {
            for (Book book : books.getAll()) {
                System.out.println(book);
            }
        }
    }

    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter("library.txt");
            PrintWriter writer = new PrintWriter(fw);
            for (Book book : books.getAll()) {
                writer.println(book.getTitle() + "," + book.getAuthor() + "," + book.getIsbn() + "," + book.getBorrowed() + "," + book.getBorrowerName());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    public void loadFromFile() {
        try {
            FileReader fr = new FileReader("library.txt");
            BufferedReader reader = new BufferedReader(fr);
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                boolean borrowed = Boolean.parseBoolean(parts[3]);
                Book book = new Book(parts[0], parts[1], parts[2]);
                if (borrowed){
                    book.borrowBook(parts[4]);
                }
                books.add(book);
            }
            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}
