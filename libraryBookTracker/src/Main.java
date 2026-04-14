import java.util.Scanner;

void main(){
    Scanner scanner = new Scanner(System.in);
    Library library = new Library();
    library.loadFromFile();
    int option = -1;
    while (option != 8) {
        getMenu();
        System.out.print("Choose an option: ");
        option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {

            case 1 -> library.addBook(addBook(scanner));
            case 2 -> searchByTitle(scanner,library);
            case 3 -> searchByAuthor(scanner,library);
            case 4 -> searchByISBN(scanner,library);
            case 5 -> borrowBook(scanner,library);
            case 6 -> returnBook(scanner,library);
            case 7 -> library.printAllBooks();
            case 8 -> {
                library.saveToFile();
                System.out.println("Good bye!");

            }

        }
    }


}

public void getMenu(){
    System.out.println("Welcome to the Library!");
    System.out.println("1. Add a book");
    System.out.println("2. Search for the book");
    System.out.println("3. Search for the author");
    System.out.println("4. Search for the ISBN");
    System.out.println("5. Borrow a book");
    System.out.println("6. Return a book");
    System.out.println("7. List all books");
    System.out.println("8. Exit");
}

public Book addBook(Scanner scanner){
    System.out.println("Enter the title: ");
    String bookTitle = scanner.nextLine();
    System.out.println("Enter the author: ");
    String bookAuthor = scanner.nextLine();
    System.out.println("Enter the ISBN number: ");
    String bookISBN = scanner.nextLine();
    return new Book(bookTitle, bookAuthor, bookISBN);
}

public void searchByTitle(Scanner scanner,Library library){
    System.out.println("Enter book title: ");
    String title = scanner.nextLine();

    Book book = library.searchByTitle(title);
    if (book == null) {
        System.out.println("Book not found");
    } else {
        System.out.println(book.toString());
    }
}

public void searchByAuthor(Scanner scanner,Library library){
    System.out.println("Enter book author: ");
    String author = scanner.nextLine();
    ArrayList<Book> books = library.searchByAuthor(author);
    if (books.isEmpty()) {
        System.out.println("Author not found");
    }else
        for (Book book : books) {
            System.out.println(book);
        }
}

public void searchByISBN(Scanner scanner,Library library){
    System.out.println("Enter book ISBN: ");
    String isbn = scanner.nextLine();
    Book book = library.searchByISBN(isbn);
    if (book == null) {
        System.out.println("ISBN not found");
    }else {
        System.out.println(book.toString());
    }

}

public void borrowBook(Scanner scanner, Library library){

    System.out.println("Enter your name: ");
    String name = scanner.nextLine();
    System.out.println("Enter book title: ");
    String title = scanner.nextLine();
    try {
        library.borrowBook(title, name);
    } catch (BookNotFoundException e) {
        System.out.println(e.getMessage());
    } catch (BookAlreadyBorrowedException e) {
        System.out.println(e.getMessage());
    }
}

public void returnBook(Scanner scanner, Library library){
    System.out.println("Enter book title: ");
    String title = scanner.nextLine();
    try {
        library.returnBook(title);
    } catch (BookNotFoundException e) {
        System.out.println(e.getMessage());
    } catch (BookNotBorrowedException e) {
        System.out.println(e.getMessage());
    }
}
