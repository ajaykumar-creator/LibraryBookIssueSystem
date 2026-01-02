package LibraryBookIssueSystem;

public abstract class Book implements BookInterface {
    private String bookId;
    private int fine;
    private Student student;

    public void issueBook() {
        fine = 50;
        System.out.println("Book issued to: ");
        System.out.println(student.getStudentName());
    }


    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public int getFine() {
        return fine;
    }

    public void setFine(int fine) {
        this.fine = fine;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
