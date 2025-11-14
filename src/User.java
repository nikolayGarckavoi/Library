import java.util.*;
public class User {
    private final int id;
    private final String name;
    private final List<Loan> history = new ArrayList<>();

    public User(int id, String name) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getHistory() {
        return Collections.unmodifiableList(history);
    }

    void addLoanToHistory(Loan loan) { // package-private
        history.add(loan);
    }

    @Override
    public String toString() {
        return String.format("User{id=%d, name='%s'}", id, name);
    }
}
