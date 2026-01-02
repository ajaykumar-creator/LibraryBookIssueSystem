package LibraryBookIssueSystem;
import java.util.Scanner;
public class Main {


        public static void main() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter student name:");
            String name1 = sc.nextLine();
            System.out.println("Enter book type for Student 1:");
            String type1 = sc.nextLine();

            Student student1 = new Student(name1, type1);

            if (student1.getBookType().equals("Regular")) {

                RegularBook regular = new RegularBook("B101", student1);
                BookInterface[] rr = student1.getBook();
                rr[0]=regular;
                regular.issueBook();
                System.out.println("STUDENT 1:");
                System.out.println("Fine:");
                System.out.println(rr[0].getFine());
                System.out.println("Book ID:");
                System.out.println(rr[0].getBookId());

            }
            else if (student1.getBookType().equals("Reference")) {

                ReferenceBook reference = new ReferenceBook("B101", student1);
                BookInterface[] rr = student1.getBook();
                rr[1]=reference;
                reference.issueBook();
                System.out.println("STUDENT 1:");
                System.out.println("Fine:");
                System.out.println(rr[1].getFine());
                System.out.println("Book ID:");
                System.out.println(rr[1].getBookId());
            }
            else {
                System.out.println("Book type not available");
            }

            System.out.println("Enter student name:");
            String name2 = sc.nextLine();

            System.out.println("Enter book type for Student 2:");
            String type2 = sc.nextLine();

            Student student2 = new Student(name2,type2);
            if (student2.getBookType().equals("Regular")) {
                RegularBook regular = new RegularBook("B202", student2);
                BookInterface[] rr = student2.getBook();
                rr[0]=regular;
                regular.issueBook();
                System.out.println("STUDENT 2:");
                System.out.println("Fine:");
                System.out.println(rr[0].getFine());
                System.out.println("Book ID:");
                System.out.println(rr[0].getBookId());

            }
            else if (student2.getBookType().equals("Reference")) {
                ReferenceBook reference = new ReferenceBook("B202", student2);
                BookInterface[] rr = student1.getBook();
                rr[1]=reference;
                reference.issueBook();
                System.out.println("STUDENT 2:");
                System.out.println("Fine:");
                System.out.println(rr[1].getFine());
                System.out.println("Book ID:");
                System.out.println(rr[1].getBookId());
            }
            else {
                System.out.println("Book type not available");
            }
        }
    }
