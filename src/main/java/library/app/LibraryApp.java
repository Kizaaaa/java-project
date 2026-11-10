package library.app;

import library.exception.ItemNotAvailableException;
import library.exception.LibraryException;
import library.model.Item;
import library.model.Member;
import library.model.MemberType;
import library.report.ReportGenerator;
import library.repository.ItemRepository;
import library.repository.MemberRepository;
import library.reservation.ConsoleNotifier;
import library.reservation.ReservationService;
import library.service.CatalogService;
import library.service.LoanService;
import library.service.StandardFineCalculator;

import java.util.List;

public class LibraryApp {

    public static void main(String[] args) {
        ItemRepository itemRepository = new ItemRepository();
        MemberRepository memberRepository = new MemberRepository();
        CatalogService catalog = new CatalogService(itemRepository);
        ReservationService reservations = new ReservationService(new ConsoleNotifier());
        LoanService loans = new LoanService(itemRepository, memberRepository, new StandardFineCalculator(),
                reservations);
        ReportGenerator reports = new ReportGenerator();

        seedCatalog(catalog);
        registerMembers(memberRepository);

        System.out.print(reports.catalogReport(catalog.listAll()));
        List<Item> found = catalog.searchByTitle("java");
        System.out.println("Search 'java': " + found.size() + " result(s)");
        List<Item> recent = catalog.searchByTitle("java", 2010);
        System.out.println("Search 'java' since 2010: " + recent.size() + " result(s)");

        simulateLoans(loans);
        System.out.print(reports.loanReport(loans.getActiveLoans(), 30));
        System.out.println("Available to borrow: " + catalog.countAvailable());
    }

    private static void seedCatalog(CatalogService catalog) {
        catalog.addBook("B001", "Effective Java", 2018, 412, "Joshua Bloch", "9780134685991");
        catalog.addBook("B002", "Clean Code", 2008, 464, "Robert C. Martin", "9780132350884");
        catalog.addBook("B003", "Java Concurrency in Practice", 2006, 432, "Brian Goetz", "9780321349606");
        catalog.addMagazine("J001", "Communications of the ACM", 2024, 100, 67);
        try {
            catalog.addBook("B999", "Broken Record", 2020, 10, "Nobody", "1234567890123");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }

    private static void registerMembers(MemberRepository members) {
        members.save(new Member("M001", "Andi", MemberType.STUDENT));
        members.save(new Member("M002", "Budi", MemberType.GUEST));
        members.save(new Member("M003", "Citra", MemberType.LECTURER));
    }

    private static void simulateLoans(LoanService loans) {
        try {
            loans.borrowItem("B001", "M001", 1);
            loans.borrowItem("B002", "M002", 3);
            loans.reserveItem("B002", "M003", 4);
            loans.returnItem("B002", 25);
            loans.borrowItem("B002", "M003", 26);
            loans.borrowItem("B001", "M002", 27);
        } catch (ItemNotAvailableException e) {
            System.out.println("Not available: " + e.getMessage());
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Active loans: " + loans.getActiveLoans().size());
    }
}
