package library.service;

import library.model.Book;
import library.model.Item;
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

    public void printCatalog() {
        List<Item> all = repository.findAll();
        System.out.println("Catalog (" + all.size() + " items)");
        for (Item item : all) {
            System.out.println(" - " + item.describe());
        }
    }
}
