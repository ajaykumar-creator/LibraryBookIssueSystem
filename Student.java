package LibraryBookIssueSystem;



public class Student implements StudentInterface{


        private String studentName;
        private String bookType;

    private BookInterface[] Book = new BookInterface[2];
        public Student(String studentName, String bookType) {
            this.studentName = studentName;
            this.bookType = bookType;
        }




    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getBookType() {
        return bookType;
    }

    public void setBookType(String bookType) {
        this.bookType = bookType;
    }

    public BookInterface[] getBook() {
        return Book;
    }

    public void setBook(BookInterface[] book) {
        Book = book;
    }
}


