package library;

public class InvalidRollNumberException extends Exception {
    private String rollNumber;

    public InvalidRollNumberException(String rollNumber) {
        super("Invalid Roll Number format: '" + rollNumber + "'. Roll number must be numeric only (e.g., 12345).");
        this.rollNumber = rollNumber;
    }

    public String getRollNumber() {
        return rollNumber;
    }
}
