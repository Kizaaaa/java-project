package library.model;

public class Dvd extends Item implements Borrowable {
    private final int durationMinutes;
    private boolean available = true;

    public Dvd(String id, String title, int year, int durationMinutes) {
        super(id, title, year);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String describe() {
        return getTitle() + " [DVD, " + durationMinutes + " min]";
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void markBorrowed() {
        available = false;
    }

    @Override
    public void markReturned() {
        available = true;
    }
}
