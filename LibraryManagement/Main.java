import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Orchestrator library = new Orchestrator(new FlatRateStrategy());

        library.addBook("Clean Code", 1);
        library.addBook("Effective Java", 2);
        library.addBook("Refactoring", 3);
        library.addBook("Head First Design Patterns", 4);

        library.addUser("Harsha", 101);
        library.addUser("Vishnu", 102);

        System.out.println("--- Rent 3 books (limit) then a 4th ---");
        System.out.println("Rent book 1: " + library.rentBook(101, 1));
        System.out.println("Rent book 2: " + library.rentBook(101, 2));
        System.out.println("Rent book 3: " + library.rentBook(101, 3));
        System.out.println("Rent book 4 (should fail, limit): " + library.rentBook(101, 4));

        System.out.println("\n--- Book already rented ---");
        System.out.println("Other user rents book 1 (should fail): " + library.rentBook(102, 1));

        System.out.println("\n--- Return on time ---");
        System.out.println("Fee for book 1: " + library.chargeBook(101, 1));

        System.out.println("\n--- Return late (borrowed 20 days ago, expect 60) ---");
        library.users.get(101).borrow(library.bookMap.get(2), LocalDate.now().minusDays(20));
        System.out.println("Fee for book 2: " + library.chargeBook(101, 2));

        System.out.println("\n--- Exactly 14 days (expect 0) and 15 days (expect 10) ---");
        library.users.get(101).borrow(library.bookMap.get(3), LocalDate.now().minusDays(14));
        System.out.println("Fee for book 3 (14 days): " + library.chargeBook(101, 3));
        library.rentBook(102, 3);
        library.users.get(102).borrow(library.bookMap.get(3), LocalDate.now().minusDays(15));
        System.out.println("Fee for book 3 (15 days): " + library.chargeBook(102, 3));

        System.out.println("\n--- Invalid operations ---");
        System.out.println("Return a book never rented: " + library.chargeBook(102, 4));
        System.out.println("Rent with unknown user: " + library.rentBook(999, 4));
        System.out.println("\n--- Removing while in use ---");
        System.out.println("Rent book 4: " + library.rentBook(101, 4));
        library.removeBook(4);
        library.removeUser(101);
        System.out.println("Return book 4, fee: " + library.chargeBook(101, 4));
        library.removeBook(4);
        library.removeUser(101);
    }
}
