package library.service;

import library.model.Book;
import library.model.Borrowable;
import library.model.Dvd;
import library.model.Item;
import library.model.Magazine;
import library.repository.ItemRepository;

import java.util.ArrayList;
import java.util.List;

public class CatalogService {
    private final ItemRepository repository;

    public CatalogService(ItemRepository repository) {
        this.repository = repository;
    }

    public Book addBook(String id, String title, int year, String author, String isbn) {
        Book book = new Book(id, title, year, author, isbn);
        repository.save(book);
        return book;
    }

    public Magazine addMagazine(String id, String title, int year, int issueNumber) {
        Magazine magazine = new Magazine(id, title, year, issueNumber);
        repository.save(magazine);
        return magazine;
    }

    public Dvd addDvd(String id, String title, int year, int durationMinutes) {
        Dvd dvd = new Dvd(id, title, year, durationMinutes);
        repository.save(dvd);
        return dvd;
    }

    public List<Item> searchByTitle(String keyword) {
        List<Item> result = new ArrayList<>();
        List<Item> all = repository.findAll();
        for (int i = 0; i < all.size(); i++) {
            Item item = all.get(i);
            if (item.getTitle().contains(keyword)) {
                result.add(item);
            }
        }
        return result;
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
