import java.util.*;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryImpl();

            library.addBook(new Book(1, "1984", "George Orwell", 1949));
            library.addBook(new Book(2, "Brave New World", "Aldous Huxley", 1932));
            library.addBook(new Book(3, "The Hobbit", "J.R.R. Tolkien", 1937));
            library.addBook(new Book(4,"Batman","dc",2025));


            library.addUser(new User(100, "Leo"));
            library.addUser(new User(101, "Oleg"));


            System.out.println("Доступные книги:");
            library.listAvailableBooks().forEach(System.out::println);

            library.loanBook(1, 100,"1984");

            System.out.println("\nПосле выдачи книги 1 Leo:");
            System.out.println("Доступные книги:");
            library.listAvailableBooks().forEach(System.out::println);
            System.out.println("Выданные книги:");
            library.listLoanedBooks().forEach(System.out::println);

            library.returnBook(1, 100);
            System.out.println("\nПосле возврата книги 1 leo:");
            System.out.println("Доступные книги:");
            library.listAvailableBooks().forEach(System.out::println);
            System.out.println("Выданные книги:");
            library.listLoanedBooks().forEach(System.out::println);


            System.out.println("\nИстория leo:");
            library.getUserHistory(100).forEach(System.out::println);

            Bibliotecar arkasha = new Bibliotecar(1,"Arkadi",2);
            arkasha.uznatStaz();
            arkasha.ban();

            Uborsshik vanya = new Uborsshik(1,"vanya",5);
            vanya.clear();
            System.out.println(vanya.getName());


        }
    }
