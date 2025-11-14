import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    // Book management
    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    // User management
    public void registerUser(User user) {
        users.add(user);
    }

    public User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // Borrow and return
    public boolean borrowBook(String userId, String isbn) {
        User user = findUserById(userId);
        if (user == null) return false;

        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.isAvailable()) {
                book.setAvailable(false);
                user.borrowBook(book);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(String userId, String isbn) {
        User user = findUserById(userId);
        if (user == null) return false;

        for (Book book : user.getBorrowedBooks()) {
            if (book.getIsbn().equals(isbn)) {
                book.setAvailable(true);
                user.returnBook(book);
                return true;
            }
        }
        return false;
    }

    // Display methods
    public void displayBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }
}