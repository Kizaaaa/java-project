package library.model;

/**
 * One item lent to one member. Days are counted as plain integers to keep the example simple.
 */
public class Loan {
    private final Item item;
    private final Member member;
    private final int borrowDay;
    private final int dueDay;
    private int returnDay = -1;

    public Loan(Item item, Member member, int borrowDay, int loanDays) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + loanDays;
    }

    public Item getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getBorrowDay() {
        return borrowDay;
    }

    public int getDueDay() {
        return dueDay;
    }

    public boolean isActive() {
        return returnDay < 0;
    }

    public void close(int day) {
        returnDay = day;
    }

    public boolean isOverdue(int today) {
        return daysOverdue(today) > 0;
    }

    public int daysOverdue(int today) {
        int lastDay = isActive() ? today : returnDay;
        if (lastDay <= dueDay) {
            return 0;
        }
        return lastDay - dueDay;
    }
}
