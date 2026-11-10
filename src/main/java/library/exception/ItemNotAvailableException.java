package library.exception;

public class ItemNotAvailableException extends LibraryException {
    private final String itemId;

    public ItemNotAvailableException(String itemId) {
        super("Item " + itemId + " is currently on loan");
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }
}
