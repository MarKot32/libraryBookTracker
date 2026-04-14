public class Book {
    private String title;
    private String author;
    private String isbn;
    private String borrowerName;
    private boolean isBorrowed;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public boolean getBorrowed() {
        return isBorrowed;
    }

   public void borrowBook(String borrowerName) {
        isBorrowed = true;
        this.borrowerName = borrowerName;
   }

   public void returnBook() {
        isBorrowed = false;
        this.borrowerName = null;
   }

    private String displayStatus(boolean borrowed) {
        if (!borrowed) {
            return "Available";
        } else {
            return "Borrowed by " + borrowerName;
        }
    }

    @Override
    public String toString() {

        return "\""+title+"\"" + " " +"by " +  author + " " + "["+"ISBN: "+isbn+"]" + " " + "- "+ displayStatus(isBorrowed);
    }
}