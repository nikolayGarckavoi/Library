import java.util.*;
public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final int year;
    private boolean isAvailable = true;

    public Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    void setAvailable(boolean available) { // package-private
        this.isAvailable = available;
    }

    @Override
    public String toString() {
        return String.format("Book{id=%d, title='%s', author='%s', year=%d, available=%s}",
                id, title, author, year, isAvailable);
    }
}
