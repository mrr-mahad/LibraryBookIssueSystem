package library;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import java.util.*;

public class LibrarySystem extends JFrame {

    private JTextField txtName, txtRollNo, txtIssueDate, txtReturnDate;
    private JTextArea  txtRemarks;
    private JComboBox<String> cmbCategory;
    private JRadioButton rbNew, rbOld;
    private ButtonGroup  bgEdition;
    private JLabel lblBookTitle;

    private final Map<String, String> issuedBooks = new HashMap<>();

    public LibrarySystem() {
        setTitle("Library Book Issue System - UCP");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        buildUI();
        issuedBooks.put("Introduction to AI", "Ali Hassan");
    }

    private void buildUI() {
        Color BG        = new Color(245, 247, 252);
        Color HEADER_BG = new Color(26,  54,  126);
        Color ACCENT    = new Color(52,  101, 204);
        Color BTN_RESET = new Color(108, 117, 125);
        Color BTN_EXIT  = new Color(185,  28,  28);
        Font  LABEL_F   = new Font("Segoe UI", Font.BOLD,  13);
        Font  INPUT_F   = new Font("Segoe UI", Font.PLAIN, 13);
        Font  HEADER_F  = new Font("Segoe UI", Font.BOLD,  20);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel title = new JLabel("Library Book Issue System", SwingConstants.CENTER);
        title.setFont(HEADER_F);
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("University of Central Punjab - Faculty of IT & CS", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        sub.setForeground(new Color(180, 200, 255));

        header.add(title, BorderLayout.CENTER);
        header.add(sub,   BorderLayout.SOUTH);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(20, 30, 10, 30),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(ACCENT, 1, true),
                        "  Student & Book Details  ",
                        TitledBorder.LEFT, TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 13), ACCENT)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(7, 8, 7, 8);
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Row 0: Student Name (full width)
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("Student Name :", LABEL_F), gc);
        txtName = makeTextField(INPUT_F);
        gc.gridx = 1; gc.weightx = 1; gc.gridwidth = 3;
        form.add(txtName, gc);
        row++;

        // Row 1: Roll Number | Book Edition side by side
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("Roll Number :", LABEL_F), gc);
        txtRollNo = makeTextField(INPUT_F);
        gc.gridx = 1; gc.weightx = 1; gc.gridwidth = 1;
        form.add(txtRollNo, gc);

        gc.gridx = 2; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("  Book Edition :", LABEL_F), gc);
        rbNew = new JRadioButton("New Edition");
        rbOld = new JRadioButton("Old Edition");
        rbNew.setFont(INPUT_F); rbNew.setBackground(BG);
        rbOld.setFont(INPUT_F); rbOld.setBackground(BG);
        bgEdition = new ButtonGroup();
        bgEdition.add(rbNew);
        bgEdition.add(rbOld);
        JPanel pnlRadio = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pnlRadio.setBackground(BG);
        pnlRadio.add(rbNew);
        pnlRadio.add(rbOld);
        gc.gridx = 3; gc.weightx = 1; gc.gridwidth = 1;
        form.add(pnlRadio, gc);
        row++;

        // Row 2: Book Category | Book Title side by side
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("Book Category :", LABEL_F), gc);
        String[] cats = {"-- Select Category --", "Programming", "Artificial Intelligence",
                         "Databases", "Networking", "Mathematics", "Physics"};
        cmbCategory = new JComboBox<>(cats);
        cmbCategory.setFont(INPUT_F);
        cmbCategory.addActionListener(e -> updateBookTitle());
        gc.gridx = 1; gc.weightx = 1; gc.gridwidth = 1;
        form.add(cmbCategory, gc);

        gc.gridx = 2; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("  Book Title :", LABEL_F), gc);
        lblBookTitle = new JLabel("(select a category)");
        lblBookTitle.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblBookTitle.setForeground(new Color(90, 90, 90));
        gc.gridx = 3; gc.weightx = 1; gc.gridwidth = 1;
        form.add(lblBookTitle, gc);
        row++;

        // Row 3: Issue Date | Return Date side by side
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("Issue Date :", LABEL_F), gc);
        txtIssueDate = makeTextField(INPUT_F);
        txtIssueDate.setToolTipText("Format: dd-MM-yyyy");
        gc.gridx = 1; gc.weightx = 1; gc.gridwidth = 1;
        form.add(txtIssueDate, gc);

        gc.gridx = 2; gc.weightx = 0; gc.gridwidth = 1;
        form.add(makeLabel("  Return Date :", LABEL_F), gc);
        txtReturnDate = makeTextField(INPUT_F);
        txtReturnDate.setToolTipText("Format: dd-MM-yyyy");
        gc.gridx = 3; gc.weightx = 1; gc.gridwidth = 1;
        form.add(txtReturnDate, gc);
        row++;

        // Row 4: Remarks (full width)
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0; gc.gridwidth = 1;
        gc.anchor = GridBagConstraints.NORTHWEST;
        form.add(makeLabel("Remarks :", LABEL_F), gc);
        txtRemarks = new JTextArea(3, 20);
        txtRemarks.setFont(INPUT_F);
        txtRemarks.setLineWrap(true);
        txtRemarks.setWrapStyleWord(true);
        JScrollPane spRemarks = new JScrollPane(txtRemarks);
        spRemarks.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        gc.gridx = 1; gc.weightx = 1; gc.gridwidth = 3; gc.anchor = GridBagConstraints.WEST;
        form.add(spRemarks, gc);

        // Button bar
        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 10));
        btnBar.setBackground(BG);

        JButton btnIssue = makeButton("   Issue Book   ", ACCENT,    Color.WHITE);
        JButton btnReset = makeButton("     Reset      ", BTN_RESET, Color.WHITE);
        JButton btnExit  = makeButton("      Exit      ", BTN_EXIT,  Color.WHITE);

        btnIssue.addActionListener(e -> onIssueBook());
        btnReset.addActionListener(e -> onReset());
        btnExit .addActionListener(e -> onExit());

        btnBar.add(btnIssue);
        btnBar.add(btnReset);
        btnBar.add(btnExit);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(form,   BorderLayout.CENTER);
        add(btnBar, BorderLayout.SOUTH);
    }

    private final Map<String, String> categoryBooks = new LinkedHashMap<>() {{
        put("Programming",            "Java Programming - 8th Edition");
        put("Artificial Intelligence","Introduction to AI");
        put("Databases",              "Database System Concepts - 7th Edition");
        put("Networking",             "Computer Networks - Tanenbaum");
        put("Mathematics",            "Discrete Mathematics & Its Applications");
        put("Physics",                "University Physics - Young & Freedman");
    }};

    private void updateBookTitle() {
        String cat = (String) cmbCategory.getSelectedItem();
        if (cat == null || cat.startsWith("--")) {
            lblBookTitle.setText("(select a category)");
        } else {
            lblBookTitle.setText(categoryBooks.getOrDefault(cat, "Unknown Book"));
        }
    }

    private void onIssueBook() {
        try {
            validateNotEmpty(txtName.getText(),      "Student Name");
            validateNotEmpty(txtRollNo.getText(),    "Roll Number");
            validateNotEmpty(txtIssueDate.getText(), "Issue Date");
            validateNotEmpty(txtReturnDate.getText(),"Return Date");

            String roll = txtRollNo.getText().trim();
            validateRollNumber(roll);

            String category = (String) cmbCategory.getSelectedItem();
            if (category == null || category.startsWith("--")) {
                throw new NullSelectionException("Book Category");
            }

            if (!rbNew.isSelected() && !rbOld.isSelected()) {
                throw new NullSelectionException("Book Edition (New / Old)");
            }

            String issueStr  = txtIssueDate.getText().trim();
            String returnStr = txtReturnDate.getText().trim();
            validateDates(issueStr, returnStr);

            String bookTitle = categoryBooks.get(category);
            if (issuedBooks.containsKey(bookTitle)) {
                throw new BookAlreadyIssuedException(bookTitle, issuedBooks.get(bookTitle));
            }

            String edition = rbNew.isSelected() ? "New Edition" : "Old Edition";
            String name    = txtName.getText().trim();
            issuedBooks.put(bookTitle, name);

            JOptionPane.showMessageDialog(this,
                    "Book Issued Successfully!\n\n"
                    + "Student Name : " + name      + "\n"
                    + "Roll Number  : " + roll      + "\n"
                    + "Book Title   : " + bookTitle + "\n"
                    + "Category     : " + category  + "\n"
                    + "Edition      : " + edition   + "\n"
                    + "Issue Date   : " + issueStr  + "\n"
                    + "Return Date  : " + returnStr,
                    "Book Issued", JOptionPane.INFORMATION_MESSAGE);

        } catch (EmptyFieldException e) {
            JOptionPane.showMessageDialog(this,
                    "Empty Field Error!\n\n" + e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (InvalidRollNumberException e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Roll Number!\n\n" + e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (InvalidDateException e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Date!\n\n" + e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (NullSelectionException e) {
            JOptionPane.showMessageDialog(this,
                    "Selection Error!\n\n" + e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Number Format Error!\n\nRoll number must contain digits only.\n" + e.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);

        } catch (BookAlreadyIssuedException e) {
            JOptionPane.showMessageDialog(this,
                    "Book Already Issued!\n\n" + e.getMessage(),
                    "Issue Error", JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unexpected Error!\n\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);

        } finally {
            JOptionPane.showMessageDialog(this,
                    "Operation Completed.\n(Finally block executed - cleanup done.)",
                    "Operation Status", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void validateNotEmpty(String value, String fieldName) throws EmptyFieldException {
        if (value == null || value.trim().isEmpty()) {
            throw new EmptyFieldException(fieldName);
        }
    }

    private void validateRollNumber(String roll) throws InvalidRollNumberException {
        if (!roll.matches("\\d+")) {
            throw new InvalidRollNumberException(roll);
        }
        try {
            Long.parseLong(roll);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Roll number too large or malformed: " + roll);
        }
    }

    private void validateDates(String issueStr, String returnStr) throws InvalidDateException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);
        Date issueDate, returnDate;
        try {
            issueDate = sdf.parse(issueStr);
        } catch (ParseException e) {
            throw new InvalidDateException("Issue Date format is invalid. Use dd-MM-yyyy");
        }
        try {
            returnDate = sdf.parse(returnStr);
        } catch (ParseException e) {
            throw new InvalidDateException("Return Date format is invalid. Use dd-MM-yyyy");
        }
        if (!returnDate.after(issueDate)) {
            throw new InvalidDateException(
                    "Return Date (" + returnStr + ") must be later than Issue Date (" + issueStr + ").");
        }
    }

    private void onReset() {
        txtName.setText("");
        txtRollNo.setText("");
        txtIssueDate.setText("");
        txtReturnDate.setText("");
        txtRemarks.setText("");
        cmbCategory.setSelectedIndex(0);
        bgEdition.clearSelection();
        lblBookTitle.setText("(select a category)");
    }

    private void onExit() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit the Library System?",
                "Exit Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    private JLabel makeLabel(String text, Font f) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(f);
        return lbl;
    }

    private JTextField makeTextField(Font f) {
        JTextField tf = new JTextField(18);
        tf.setFont(f);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return tf;
    }

    private JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        return btn;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LibrarySystem().setVisible(true));
    }
}
