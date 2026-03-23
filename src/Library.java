import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class Library {

    private List<Book> books = new ArrayList<>();
    private final String FILE_PATH = "library_data.txt";

    public Library() {
        this.books = new ArrayList<>();
        loadFromFile();
    }

    public void addBook(Book book) {
        for (Book b : books){
            if (b.getIsbn().equals(book.getIsbn())){
                System.out.println("Book with ISBN " + book.getIsbn() + " already exists!");
                return;
            }
        }
        books.add(book);
        saveToFile();
        System.out.println("Book with ISBN " + book.getIsbn() + " has been added Successfully!");
    }

    public void removeBook(String isbn) {
        boolean removed = books.removeIf(book ->
                book.getIsbn().equals(isbn));
        if (removed) {
            saveToFile();
            System.out.println("Book with ISBN " + isbn + " has been removed successfully!");
        } else {
            System.out.println("Book with ISBN " + isbn + " was not found!");
        }
    }

    public void searchBook(String keyword){
        boolean found =  false;
        String lowKey = keyword.toLowerCase();
        System.out.println("\n Search Results for Books with keyword: " + keyword);
        for (Book b : books){
            if (b.getTitle().toLowerCase().contains(lowKey) ||
            b.getAuthor().toLowerCase().contains(lowKey) ||
            b.getIsbn().contains(keyword)){
                System.out.println(b);
                found = true;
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

    private void saveToFile(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))){
            for (Book b : books){
                String line = String.join(";",
                        b.getId().toString(),
                        b.getTitle(),
                        b.getAuthor(),
                        b.getIsbn(),
                        b.getPublisher(),
                        b.getPublicationYear().toString(),
                        b.getGenre().name(),
                        b.getNumberOfPages().toString(),
                        b.getLanguage(),
                        b.getQuantity().toString(),
                        b.getRating().toString(),
                        String.valueOf(b.isAvailable()),
                        b.getPrice().toString(),
                        b.getAddedDate().toString()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e){
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    private void loadFromFile(){
        File file = new File(FILE_PATH);
        if (!file.exists())return;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 14) {
                    Book b = new  Book();
                    b.setId(Integer.parseInt(data[0]));
                    b.setTitle(data[1]);
                    b.setAuthor(data[2]);
                    b.setIsbn(data[3]);
                    b.setPublisher(data[4]);
                    b.setPublicationYear(Integer.parseInt(data[5]));
                    b.setGenre(Genre.valueOf(data[6]));
                    b.setNumberOfPages(Integer.parseInt(data[7]));
                    b.setLanguage(data[8]);
                    b.setQuantity(Integer.parseInt(data[9]));
                    b.setRating(Double.parseDouble(data[10]));
                    b.setAvailable(Boolean.parseBoolean(data[11]));
                    b.setPrice(Double.parseDouble(data[12]));
                    b.setAddedDate(LocalDateTime.parse(data[13]));

                    books.add(b);
                }
            }
        } catch(IOException | RuntimeException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
