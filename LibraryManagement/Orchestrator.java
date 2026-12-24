import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

class Orchestrator{

    static final int MAX_BOOKS_PER_USER = 3;

    Map<Integer, Book> bookMap;
    Map<Integer, Integer> rentedBy;   // bookId -> userId, present only while the book is rented
    Map<Integer, User> users;
    PricingStrategy pricingStrategy;

    Orchestrator(PricingStrategy pricingStrategy){
        this.bookMap = new HashMap<>();
        this.rentedBy = new HashMap<>();
        this.users = new HashMap<>();
        this.pricingStrategy = pricingStrategy;
    }

    void addUser(String name, int id){
        if(users.containsKey(id)){
            System.out.println("User " + id + " already exists");
            return;
        }
        users.put(id, new User(name, id));
    }

    void removeUser(int id){
        User user = users.get(id);
        if(user == null){
            System.out.println("User " + id + " not found");
            return;
        }
        if(user.borrowedCount() > 0){
            System.out.println("User " + id + " still has books, cannot remove");
            return;
        }
        users.remove(id);
    }

    void addBook(String name, int id){
        if(bookMap.containsKey(id)){
            System.out.println("Book " + id + " already exists");
            return;
        }
        bookMap.put(id, new Book(name, id));
    }

    void removeBook(int id){
        if(!bookMap.containsKey(id)){
            System.out.println("Book " + id + " not found");
            return;
        }
        if(rentedBy.containsKey(id)){
            System.out.println("Book " + id + " is rented, cannot remove");
            return;
        }
        bookMap.remove(id);
    }

    boolean rentBook(int userId, int bookId){
        User user = users.get(userId);
        Book book = bookMap.get(bookId);

        if(user == null || book == null){
            System.out.println("Invalid user or book");
            return false;
        }
        if(rentedBy.containsKey(bookId)){
            System.out.println("Book " + bookId + " is already rented");
            return false;
        }
        if(user.borrowedCount() >= MAX_BOOKS_PER_USER){
            System.out.println("User " + userId + " has reached the limit of " + MAX_BOOKS_PER_USER + " books");
            return false;
        }

        user.borrow(book, LocalDate.now());
        rentedBy.put(bookId, userId);
        return true;
    }

    // Returns the book and gives back the late fee (0 if returned on time, -1 if the return was invalid)
    int chargeBook(int userId, int bookId){
        User user = users.get(userId);
        Book book = bookMap.get(bookId);

        if(user == null || book == null){
            System.out.println("Invalid user or book");
            return -1;
        }
        LocalDate borrowDate = user.giveBack(book);
        if(borrowDate == null){
            System.out.println("User " + userId + " has not rented book " + bookId);
            return -1;
        }

        rentedBy.remove(bookId);
        return pricingStrategy.chargesTillNow(borrowDate);
    }
}
