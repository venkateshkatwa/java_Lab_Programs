// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.Locale;
import java.util.Scanner;
class emailstringoperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        System.out.println("Enter email address:");
        String email = sc.nextLine();
        System.out.println("Length: " + email.length());
        String trimmed = email.trim();
        int pos = trimmed.indexOf('@');
        if (pos < 1 || pos == trimmed.length() - 1
                || pos != trimmed.lastIndexOf('@')
                || trimmed.chars().anyMatch(Character::isWhitespace)) {
            System.out.println("Invalid email address format");
            sc.close();
            return;
        }
        email = trimmed;
        System.out.println("Username: " + email.substring(0, pos));
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Valid college email");
        else
            System.out.println("Not a college email");
        email = email.toLowerCase(Locale.ROOT);
        System.out.println("Lowercase: " + email);
        System.out.println("Enter prefix:");
        String prefix = sc.nextLine().trim().toLowerCase(Locale.ROOT);

        if (!prefix.isEmpty() && email.startsWith(prefix))
            System.out.println("Starts with prefix");
        else
            System.out.println("Does not start with prefix");
        System.out.println(email.endsWith("bmsce.ac.in"));
        System.out.println("Updated email: " +
        email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));
        System.out.println("Contains cse: " + email.contains("cse"));
        System.out.println("Contains 2025: " + email.contains("2025"));
        System.out.println("Trimmed email: " + trimmed);
        System.out.println("Enter another email:");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are same");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}
