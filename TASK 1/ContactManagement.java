
import java.util.Scanner;
import java.util.ArrayList;

public class ContactManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> contacts = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            contacts.add(sc.nextLine());
        }

        String search = sc.nextLine();
        String oldName = sc.nextLine();
        String newName = sc.nextLine();
        String deleteName = sc.nextLine();

        // Search
        if (contacts.contains(search)) {
            System.out.println("Contact Found: " + search);
        } else {
            System.out.println("Contact Not Found: " + search);
        }

        // Update
        int updateIndex = contacts.indexOf(oldName);

        if (updateIndex != -1) {
            contacts.set(updateIndex, newName);
            System.out.println("Contact Updated Successfully");
        }

        // Delete
        if (contacts.remove(deleteName)) {
            System.out.println("Contact Deleted Successfully");
        }

        System.out.println("Final Contacts: " + contacts);

        sc.close();
    }
}
