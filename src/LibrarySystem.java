import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to Library System");

        while (running){
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search for Books");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice){
                    case 1:
                        addNewBookFlow(library, scanner);
                        break;
                    case 2:
                        System.out.println("Enter Book ISBN to remove: ");
                        String isbnToRemove = scanner.nextLine();
                        library.removeBook(isbnToRemove);
                        break;
                    case 3:
                        System.out.println("Enter any title , author or ISBN to search: ");
                        String keyword = scanner.nextLine();
                        library.searchBook(keyword);
                        break;
                    case 4:
                        library.displayBooks();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Exiting Library System, Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException e){
                System.out.println("Invalid input. Please type a number.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void addNewBookFlow(Library library, Scanner scanner){
        try {
            System.out.println("\n -- Add new book --");
            Book newBook = new Book();

            System.out.println("Enter ID: ");
            newBook.setId(scanner.nextInt());
            scanner.nextLine();

            System.out.println("Enter title: ");
            newBook.setTitle(scanner.nextLine());

            System.out.println("Enter author: ");
            newBook.setAuthor(scanner.nextLine());

            System.out.println("Enter ISBN: ");
            newBook.setIsbn(scanner.nextLine());

            System.out.println("Enter Publisher: ");
            newBook.setPublisher(scanner.nextLine());

            System.out.println("Enter year of publishing: ");
            newBook.setPublicationYear(scanner.nextInt());

            System.out.println("Enter number of pages: ");
            newBook.setNumberOfPages(scanner.nextInt());

            scanner.nextLine();

            System.out.println("Enter language of book: ");
            newBook.setLanguage(scanner.nextLine());

            System.out.println("Enter rating of book: ");
            newBook.setRating(scanner.nextDouble());

            System.out.println("Is available (true/false): ");
            newBook.setAvailable(scanner.nextBoolean());
            scanner.nextLine();

            System.out.println("""
                    Enter Genre (e.g  FICTION,
                        FANTASY,
                        SCIENCE_FICTION,
                        HISTORY,
                        BIOGRAPHY,
                        TECHNOLOGY,
                        ROMANCE):""");
            String genreInput = scanner.nextLine().toUpperCase();
            newBook.setGenre(Genre.valueOf(genreInput));

            System.out.println("Enter quantity: ");
            int quantity = scanner.nextInt();
            newBook.setQuantity(quantity);
            newBook.setAvailable(quantity > 0 );


            System.out.println("Enter price: ");
            newBook.setPrice(scanner.nextDouble());

            library.addBook(newBook);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Genre entered. Book creation failed! Please try again.");
        }catch (InputMismatchException e){
            System.out.println("Invalid number entered! Please try again and type a valid number.");
            scanner.nextLine();
        }
    }
}