package library;

public class NullSelectionException extends Exception {
    private String selectionType;

    public NullSelectionException(String selectionType) {
        super("No selection made for: " + selectionType + ". Please select a valid option.");
        this.selectionType = selectionType;
    }

    public String getSelectionType() {
        return selectionType;
    }
}
