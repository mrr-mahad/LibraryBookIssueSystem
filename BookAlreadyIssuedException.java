package library;

/**
 * Custom user-defined exception (Mandatory requirement).
 * Thrown when a student tries to issue a book that is already issued.
 */
public class BookAlreadyIssuedException extends Exception {
    private String bookTitle;
    private String studentName;

    public BookAlreadyIssuedException(String bookTitle, String studentName) {
        super("The book '" + bookTitle + "' is already issued to student: " + studentName + ". Please choose another book.");
        this.bookTitle = bookTitle;
        this.studentName = studentName;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getStudentName() {
        return studentName;
    }
}
