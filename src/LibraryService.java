import java.util.*;
public interface LibraryService {
    void addBook(Book book) ;
    void addUser(User user) ;
    void loanBook(int bookId, int userId,String title) ;
    void returnBook(int bookId, int userId) ;
    List<Book> listAvailableBooks();
    List<Book> listLoanedBooks();
    List<Loan> getUserHistory(int userId) ;
}
