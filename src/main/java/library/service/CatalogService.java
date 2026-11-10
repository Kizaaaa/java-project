package library.service;

import library.model.Book;
import library.model.Borrowable;
import library.model.Dvd;
import library.model.Item;
import library.model.Magazine;
import library.repository.ItemRepository;
import library.util.Validator;

import java.util.ArrayList;
import java.util.List;

public class CatalogService {
    private final ItemRepository repository;

    public CatalogService(ItemRepository repository) {
        this.repository = repository;
    }

    public Book addBook(String id, String title, int year, int pages, String author, String isbn) {
        Validator.requireText(title, "title");
        Validator.requireText(author, "author");
        if (!Validator.isValidIsbn13(isbn)) {
            throw new IllegalArgumentException("Invalid ISBN-13: " + isbn);
        }
        Book book = new Book(id, title, year, pages, author, isbn);
        repository.save(book);
        return book;
    }

    public Magazine addMagazine(String id, String title, int year, int pages, int issueNumber) {
        Validator.requireText(title, "title");
        Magazine magazine = new Magazine(id, title, year, pages, issueNumber);
        repository.save(magazine);
        return magazine;
    }

    public Dvd addDvd(String id, String title, int year, int durationMinutes) {
        Validator.requireText(title, "title");
        Dvd dvd = new Dvd(id, title, year, durationMinutes);
        repository.save(dvd);
        return dvd;
    }

    /** Case-insensitive search on the title. */
    public List<Item> searchByTitle(String keyword) {
        String needle = keyword.toLowerCase();
        List<Item> result = new ArrayList<>();
        List<Item> all = repository.findAll();
        for (int i = 0; i < all.size(); i++) {
            Item item = all.get(i);
            if (item.getTitle().toLowerCase().contains(needle)) {
                result.add(item);
            }
        }
        return result;
    }

    /** Same as {@link #searchByTitle(String)} but only keeps items published since {@code fromYear}. */
    public List<Item> searchByTitle(String keyword, int fromYear) {
        List<Item> recent = new ArrayList<>();
        List<Item> matches = searchByTitle(keyword);
        for (int i = 0; i < matches.size(); i++) {
            Item item = matches.get(i);
            if (item.getYear() >= fromYear) {
                recent.add(item);
            }
        }
        return recent;
    }

    public int countAvailable() {
        int count = 0;
        List<Item> all = repository.findAll();
        for (int i = 0; i < all.size(); i++) {
            Item item = all.get(i);
            if (item instanceof Borrowable && ((Borrowable) item).isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public void printCatalog() {
        List<Item> all = repository.findAll();
        System.out.println("Catalog (" + all.size() + " items)");
        for (Item item : all) {
            System.out.println(" - " + item.describe());
        }
    }
}
