package library;

public class EmptyFieldException extends Exception {
    private String fieldName;

    public EmptyFieldException(String fieldName) {
        super("Required field is empty: " + fieldName);
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
