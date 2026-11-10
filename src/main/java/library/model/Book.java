package library.model;

public class Book extends Item {
    private final String author;
    private final String isbn;

    public Book(String id, String title, int year, String author, String isbn) {
        super(id, title, year);
        this.author = author;
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String describe() {
        return getTitle() + " by " + author + " (" + getYear() + ")";
    }
}
