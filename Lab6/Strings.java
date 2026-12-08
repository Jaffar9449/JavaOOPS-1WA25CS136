import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        // 1. Find length
        System.out.println("Length: " + email.length());

        // 2. Extract username
        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE email");
        else
            System.out.println("Not a BMSCE email");

        // 4. Convert to lowercase
        System.out.println("Lowercase: " + email.toLowerCase());

        // 5. Check prefix
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        System.out.println(email.startsWith(prefix));

        // 6. Check ending
        System.out.println(email.endsWith("bmsce.ac.in"));

        // 7. Replace domain
        System.out.println(email.replace("bmsce.ac.in",
                                         "cse.bmsce.ac.in"));

        // 8. Check whether email contains a word
        System.out.print("Enter word to search: ");
        String word = sc.nextLine();

        System.out.println(email.contains(word));

        // 9. Remove extra spaces
        System.out.println("Trimmed: " + email.trim());

        // 10. Compare two emails
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}
