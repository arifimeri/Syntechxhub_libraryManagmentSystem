import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        for (Book b : books){
            if (b.getIsbn().equals(book.getIsbn())){
                System.out.println("Book with ISBN " + book.getIsbn() + " already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("Book with ISBN " + book.getIsbn() + " has been added Successfully!");
    }

    public void removeBook(String isbn){
        Book bookToRemove = null;

        for (Book b : books){
            if (b.getIsbn().equals(isbn)){
                bookToRemove = b;
                break;
            }
        }

        if (bookToRemove != null){
            books.remove(bookToRemove);
            System.out.println("Book was removed successfully!");
        }

        else
            System.out.println("Book with ISBN " + isbn + " was not found!");
    }

    public void searchBook(String keyword){
        boolean found =  false;
        System.out.println("\n Search Results for Books with keyword: " + keyword);
        for (Book b : books){
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
            b.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
            b.getIsbn().equals(keyword)){
                System.out.println(b);
            }
        }

        if (!found){
            System.out.println("Books with keyword " + keyword + " not found!");
        }
    }

    public void displayBooks(){
        if (books.isEmpty()){
            System.out.println("The Library is empty.");
        }
        System.out.println("Library");
        for (Book b : books){
            System.out.println(b.toString());
        }
    }
}
