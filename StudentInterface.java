package LibraryBookIssueSystem;

public interface StudentInterface {

    public String getStudentName();

    public void setStudentName(String studentName);

    public String getBookType();

    public void setBookType(String bookType);

    public BookInterface[] getBook();

    public void setBook(BookInterface[] book);
}


