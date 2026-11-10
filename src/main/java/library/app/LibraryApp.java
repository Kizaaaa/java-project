package library.app;

import library.model.Item;
import library.model.Member;
import library.repository.ItemRepository;
import library.repository.MemberRepository;
import library.service.CatalogService;

import java.util.List;

public class LibraryApp {

    public static void main(String[] args) {
        ItemRepository itemRepository = new ItemRepository();
        MemberRepository memberRepository = new MemberRepository();
        CatalogService catalog = new CatalogService(itemRepository);

        seedCatalog(catalog);
        registerMembers(memberRepository);

        catalog.printCatalog();
        List<Item> found = catalog.searchByTitle("Java");
        System.out.println("Search 'Java': " + found.size() + " result(s)");
    }

    private static void seedCatalog(CatalogService catalog) {
        catalog.addBook("B001", "Effective Java", 2018, "Joshua Bloch", "9780134685991");
        catalog.addBook("B002", "Clean Code", 2008, "Robert C. Martin", "9780132350884");
        catalog.addBook("B003", "Java Concurrency in Practice", 2006, "Brian Goetz", "9780321349606");
    }

    private static void registerMembers(MemberRepository members) {
        members.save(new Member("M001", "Andi"));
        members.save(new Member("M002", "Budi"));
    }
}
