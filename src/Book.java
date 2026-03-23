import java.time.LocalDateTime;

public class Book {
    private Integer id;
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private Integer publicationYear;
    private Genre genre;
    private Integer numberOfPages;
    private String language;
    private Integer quantity;
    private Double rating;
    private Boolean isAvailable;
    private Double price;
    private LocalDateTime addedDate;

    public Book() {
        this.addedDate = LocalDateTime.now(); // Automatically sets the date when a new book is created
    }

    public Book(Integer id, String title, String author, String isbn, String publisher,
                Integer publicationYear, Genre genre, Integer numberOfPages, String language,
                Integer quantity, Double rating, boolean isAvailable, Double price,
                String addedDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.numberOfPages = numberOfPages;
        this.language = language;
        this.quantity = quantity;
        this.rating = rating;
        this.isAvailable = isAvailable;
        this.price = price;
        this.addedDate = LocalDateTime.now();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Integer getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(Integer numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public LocalDateTime getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(LocalDateTime addedDate) {
        this.addedDate = addedDate;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Title: '%s' | Author: %s | ISBN: %s | Genre: %s | Qty: %d | Price: $%.2f | Available: %b",
                id, title, author, isbn, genre, quantity, price, isAvailable);
    }
}
