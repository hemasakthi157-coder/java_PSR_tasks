
import java.util.Scanner;
import java.util.ArrayList;

class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Patient> patients = new ArrayList<>();

        int n = sc.nextInt();

        // Add patients
        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();

            patients.add(new Patient(id, name, age));
        }

        int searchId = sc.nextInt();
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();
        int removeId = sc.nextInt();

        // Search patient
        boolean found = false;

        for (Patient p : patients) {

            if (p.id == searchId) {

                System.out.println("Patient Found: "
                        + p.id + " " + p.name + " " + p.age);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + searchId);
        }

        // Update patient age
        for (Patient p : patients) {

            if (p.id == updateId) {

                p.age = newAge;

                System.out.println("Patient Age Updated Successfully");
                break;
            }
        }

        // Remove patient
        for (int i = 0; i < patients.size(); i++) {

            if (patients.get(i).id == removeId) {

                patients.remove(i);

                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        // Display final patient list
        System.out.println("Final Patient List:");

        for (Patient p : patients) {

            System.out.println(p.id + " " + p.name + " " + p.age);
        }

        sc.close();
    }
}
