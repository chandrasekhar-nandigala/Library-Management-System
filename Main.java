import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Library Management System!");
        
        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Display Available Books");
            System.out.println("4. Register User");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Display Users");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch(NumberFormatException e){
                System.out.println("plz enter the valid number. ");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    System.out.println("Book added.");
                    break;
                case 2:
                    System.out.print("Enter ISBN to remove: ");
                    String removeIsbn = scanner.nextLine();
                    Book toRemove = null;
                    for (Book b : library.getAvailableBooks()) {
                        if (b.getIsbn().equals(removeIsbn)) {
                            toRemove = b;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        library.removeBook(toRemove);
                        System.out.println("Book removed.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 3:
                    System.out.println("Available Books:");
                    for (Book b : library.getAvailableBooks()) {
                        System.out.println(b);
                    }
                    break;
                case 4:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter user ID: ");
                    String userId = scanner.nextLine();
                    library.registerUser(new User(name, userId));
                    System.out.println("User registered.");
                    break;
                case 5:
                    System.out.print("Enter user ID: ");
                    String borrowUserId = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String borrowIsbn = scanner.nextLine();
                    if (library.borrowBook(borrowUserId, borrowIsbn)) {
                        System.out.println("Book borrowed.");
                    } else {
                        System.out.println("Borrow failed.");
                    }
                    break;
                case 6:
                    System.out.print("Enter user ID: ");
                    String returnUserId = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = scanner.nextLine();
                    if (library.returnBook(returnUserId, returnIsbn)) {
                        System.out.println("Book returned.");
                    } else {
                        System.out.println("Return failed.");
                    }
                    break;
                case 7:
                    System.out.println("Users:");
                    library.displayUsers();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}