package library.model;

/**
 * Magazines are reference only: they can be read in the library but never borrowed.
 */
public class Magazine extends PrintedItem {
    private final int issueNumber;

    public Magazine(String id, String title, int year, int pages, int issueNumber) {
        super(id, title, year, pages);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String describe() {
        return getTitle() + " #" + issueNumber + " (" + getYear() + ")";
    }
}
