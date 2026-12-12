// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.*;
class Student {
    String usn, name, branch;
    double cgpa;
    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }
    void display() {
        System.out.println(usn + " " + name + " " + branch + " " + cgpa);
    }
}
class Placement {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        Student s1 = new Student("1BM01", "Rahul", "CSE", 8.5);
        Student s2 = new Student("1BM02", "Priya", "ECE", 9.0);
        list.add(s1);
        list.add(s2);
        map.put(s1.usn, s1);
        map.put(s2.usn, s2);
        String key = "1BM01";
        if (map.containsKey(key)) {
            System.out.println("Student Found:");
            map.get(key).display();
        } else {
            System.out.println("Student Not Found");
        }
        map.remove("1BM02");
        list.remove(s2);
        System.out.println("\nRegistered Students:");
        Iterator<Student> i = list.iterator();
        while (i.hasNext()) {
            Student s = i.next();
            s.display();
        }
    }
}
