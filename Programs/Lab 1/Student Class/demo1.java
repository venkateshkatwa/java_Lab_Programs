// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.Scanner;
class student
{
   String usn;
   String name;
   void accept(Scanner sc)
   {
      System.out.print("Enter USN:");
      usn=sc.nextLine();
      System.out.print("Enter Name:");
      name=sc.nextLine();
   }
   void display()
   {
      System.out.println("USN : "+usn);
      System.out.println("Name : "+name);
   }
}
class demo1
{
   public static void main(String args[])
   {
      Scanner sc=new Scanner(System.in);
      student s1=new student();
      System.out.println("NAME : Venkatesh Katwa");
      System.out.println("USN : 1BM26CS436T");
      System.out.println();
      s1.accept(sc);
      System.out.println("Student 1 details:");
      s1.display();
      student s2=new student();
      s2.accept(sc);
      System.out.println("Student 2 details:");
      s2.display();
      sc.close();
   }
}