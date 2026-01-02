package LibraryBookIssueSystem;

public interface BookInterface {
    public void issueBook();
    public String getBookId() ;
    public void setBookId(String bookId) ;
    public int getFine() ;
    public void setFine(int fine) ;
    public void setStudent(Student student);
}
