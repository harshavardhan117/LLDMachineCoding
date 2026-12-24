import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

class User {

    String name;
    int id;
    Map<Book, LocalDate> borrowedBooks;

    User(String name, int id) {
        this.name = name;
        this.id = id;
        this.borrowedBooks = new HashMap<>();
    }

    void borrow(Book book, LocalDate borrowDate) {
        borrowedBooks.put(book, borrowDate);
    }

    LocalDate giveBack(Book book) {
        return borrowedBooks.remove(book);
    }

    int borrowedCount() {
        return borrowedBooks.size();
    }
}
