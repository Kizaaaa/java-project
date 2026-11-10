package library.model;

/**
 * Base class for every item in the library catalog.
 */
public abstract class Item implements Comparable<Item>, Identifiable {
    private final String id;
    private final String title;
    private final int year;

    protected Item(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    /** Short human readable description, different for each kind of item. */
    public abstract String describe();

    @Override
    public int compareTo(Item other) {
        int byTitle = title.compareToIgnoreCase(other.title);
        if (byTitle != 0) {
            return byTitle;
        }
        return Integer.compare(year, other.year);
    }
}
