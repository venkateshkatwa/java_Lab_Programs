// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.Scanner;
enum Result
{
    PASS, FAIL, ABSENT
}
class Student
{
    Result result;
    String USN;
    String name;
    Integer marks;
    boolean accept()
    {
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        USN = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Marks: ");
        if (!sc.hasNextInt()) {
            System.out.println("Marks must be an integer.");
            return false;
        }
        marks = sc.nextInt();
        return true;
    }
    void calculate()
    {
        int m = marks;
        if(m == -1)
            result = Result.ABSENT;
        else if(m >= 40)
            result = Result.PASS;
        else
            result = Result.FAIL;
    }
    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);
    }
}
class Main
{
    public static void main(String args[])
    {
        Student s = new Student();
        if (s.accept()) {
            s.calculate();
            s.display();
        }
    }
}
