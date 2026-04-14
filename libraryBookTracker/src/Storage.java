import java.util.ArrayList;

public class Storage<T> {
    private ArrayList<T> books = new ArrayList<>();


    public void add(T book) {
        books.add(book);
    }
    public T get(int index) {
        return books.get(index);
    }

    public ArrayList<T> getAll() {
        return books;
    }

    public void remove(int index) {
        books.remove(index);
    }

    public int size() {
        return books.size();
    }

   public boolean isEmpty() {
        return books.isEmpty();
   }
}
