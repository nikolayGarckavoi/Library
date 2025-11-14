import java.time.LocalDate;
public class Loan {
    private final int bookId;
    private final int userId;
    private final String title;
    private final LocalDate loanDate;
    private LocalDate returnDate;

    public Loan(int bookId, int userId,String title) {
        this.bookId = bookId;
        this.userId = userId;
        this.title = title;
        this.loanDate = LocalDate.now();
        this.returnDate = null;
    }

    public int getBookId() {
        return bookId;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void returnBook() {
        if (this.returnDate == null) {
            this.returnDate = LocalDate.now();
        }
    }

    @Override
    public String toString() {
        return String.format("Loan{bookId=%d, userId=%d,title=%s loanDate=%s, returnDate=%s}",
                bookId, userId, title, loanDate,returnDate == null ? "null" : returnDate.toString());
    }
}
