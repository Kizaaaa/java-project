package library.model;

public class Book extends PrintedItem implements Borrowable {
    private final String author;
    private final String isbn;
    private boolean available = true;

    public Book(String id, String title, int year, int pages, String author, String isbn) {
        super(id, title, year, pages);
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
        return getTitle() + " by " + author + " (" + getYear() + ", " + getPages() + " pages)";
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void markBorrowed() {
        available = false;
    }

    @Override
    public void markReturned() {
        available = true;
    }
}
