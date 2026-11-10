package library.model;

/**
 * Common parent of every item printed on paper.
 */
public abstract class PrintedItem extends Item {
    private final int pages;

    protected PrintedItem(String id, String title, int year, int pages) {
        super(id, title, year);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }
}
