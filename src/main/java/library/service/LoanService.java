package library.service;

import library.exception.ItemNotAvailableException;
import library.exception.LibraryException;
import library.model.Borrowable;
import library.model.Item;
import library.model.Loan;
import library.model.Member;
import library.model.MemberType;
import library.repository.ItemRepository;
import library.repository.Repository;
import library.reservation.ReservationService;

import java.util.ArrayList;
import java.util.List;

public class LoanService {
    private static final int DEFAULT_LOAN_DAYS = 14;

    private final ItemRepository items;
    private final Repository<Member> members;
    private final FineCalculator fineCalculator;
    private final ReservationService reservations;
    private final List<Loan> loans = new ArrayList<>();

    public LoanService(ItemRepository items, Repository<Member> members, FineCalculator fineCalculator,
                       ReservationService reservations) {
        this.items = items;
        this.members = members;
        this.fineCalculator = fineCalculator;
        this.reservations = reservations;
    }

    public Loan borrowItem(String itemId, String memberId, int today) throws LibraryException {
        Item item = items.findById(itemId);
        if (item == null) {
            throw new LibraryException("Unknown item " + itemId);
        }
        if (!(item instanceof Borrowable)) {
            throw new LibraryException(item.getTitle() + " cannot be borrowed");
        }
        Borrowable borrowable = (Borrowable) item;
        if (!borrowable.isAvailable()) {
            throw new ItemNotAvailableException(itemId);
        }
        Member member = members.findById(memberId);
        if (member == null) {
            throw new LibraryException("Unknown member " + memberId);
        }
        int activeLoans = countActiveLoans(memberId);
        int limit = maxLoansFor(member.getType());
        if (activeLoans >= limit) {
            throw new LibraryException(member.getName() + " already has " + activeLoans + " item(s) on loan");
        }
        borrowable.markBorrowed();
        Loan loan = new Loan(item, member, today, DEFAULT_LOAN_DAYS);
        loans.add(loan);
        return loan;
    }

    /** Closes the loan of an item and returns the fine owed, zero when it came back on time. */
    public long returnItem(String itemId, int today) throws LibraryException {
        Loan loan = findActiveLoan(itemId);
        if (loan == null) {
            throw new LibraryException("Item " + itemId + " is not on loan");
        }
        long fine = fineCalculator.calculateFine(loan, today);
        loan.close(today);
        Borrowable borrowable = (Borrowable) loan.getItem();
        borrowable.markReturned();
        if (fine > 0) {
            System.out.println(loan.getMember().getName() + " pays a fine of " + fine);
        }
        if (reservations.hasReservation(itemId)) {
            reservations.onItemReturned(itemId, today);
        }
        return fine;
    }

    /** Queues a member for an item that is currently on loan. */
    public void reserveItem(String itemId, String memberId, int today) throws LibraryException {
        Member member = members.findById(memberId);
        if (member == null) {
            throw new LibraryException("Unknown member " + memberId);
        }
        Loan loan = findActiveLoan(itemId);
        if (loan == null) {
            throw new LibraryException("Item " + itemId + " is on the shelf, no need to reserve it");
        }
        reservations.reserve(itemId, member, today);
    }

    public List<Loan> getActiveLoans() {
        List<Loan> active = new ArrayList<>();
        for (int i = 0; i < loans.size(); i++) {
            Loan loan = loans.get(i);
            if (loan.isActive()) {
                active.add(loan);
            }
        }
        return active;
    }

    private int maxLoansFor(MemberType type) {
        switch (type) {
            case LECTURER:
                return 10;
            case STUDENT:
                return 3;
            default:
                return 1;
        }
    }

    private int countActiveLoans(String memberId) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.isActive() && loan.getMember().getId().equals(memberId)) {
                count++;
            }
        }
        return count;
    }

    private Loan findActiveLoan(String itemId) {
        for (Loan loan : loans) {
            if (loan.isActive() && loan.getItem().getId().equals(itemId)) {
                return loan;
            }
        }
        return null;
    }
}
