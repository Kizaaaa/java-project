package library.app;

import library.exception.ItemNotAvailableException;
import library.exception.LibraryException;
import library.model.Item;
import library.model.Member;
import library.repository.ItemRepository;
import library.repository.MemberRepository;
import library.service.CatalogService;
import library.service.LoanService;

import java.util.List;

public class LibraryApp {

    public static void main(String[] args) {
        ItemRepository itemRepository = new ItemRepository();
        MemberRepository memberRepository = new MemberRepository();
        CatalogService catalog = new CatalogService(itemRepository);
        LoanService loans = new LoanService(itemRepository, memberRepository);

        seedCatalog(catalog);
        registerMembers(memberRepository);

        catalog.printCatalog();
        List<Item> found = catalog.searchByTitle("Java");
        System.out.println("Search 'Java': " + found.size() + " result(s)");

        simulateLoans(loans);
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

    private static void simulateLoans(LoanService loans) {
        try {
            loans.borrowItem("B001", "M001", 1);
            loans.borrowItem("B002", "M002", 3);
            loans.returnItem("B002", 10);
            loans.borrowItem("B001", "M002", 12);
        } catch (ItemNotAvailableException e) {
            System.out.println("Not available: " + e.getMessage());
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Active loans: " + loans.getActiveLoans().size());
    }
}
