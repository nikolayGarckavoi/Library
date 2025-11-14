import java.util.*;

public class LibraryImpl implements LibraryService {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, User> users = new HashMap<>();
    private final Map<Integer, Loan> activeLoansByBook = new HashMap<>(); // ключ — bookId

    @Override
    public synchronized void addBook(Book book)  {
        books.put(book.getId(), book);
    }

    @Override
    public synchronized void addUser(User user) {
        Objects.requireNonNull(user);
        users.put(user.getId(), user);
    }

    @Override
    public synchronized void loanBook(int bookId, int userId,String tile)  {
        Book book = books.get(bookId);

        User user = users.get(userId);

        Loan loan = new Loan(bookId, userId,tile);
        book.setAvailable(false);
        activeLoansByBook.put(bookId, loan);
        user.addLoanToHistory(loan);
    }

    @Override
    public synchronized void returnBook(int bookId, int userId)  {
        Loan loan = activeLoansByBook.get(bookId);

        loan.returnBook();
        Book book = books.get(bookId);
        if (book != null) {
            book.setAvailable(true);
        }
        activeLoansByBook.remove(bookId);
    }

    @Override
    public synchronized List<Book> listAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.isAvailable()) result.add(b);
        }
        return result;
    }

    @Override
    public synchronized List<Book> listLoanedBooks() {
        List<Book> result = new ArrayList<>();
        for (Loan loan : activeLoansByBook.values()) {
            Book b = books.get(loan.getBookId());
            if (b != null) result.add(b);
        }
        return result;
    }

    @Override
    public synchronized List<Loan> getUserHistory(int userId)  {
        User user = users.get(userId);
        return user.getHistory();
    }
}
