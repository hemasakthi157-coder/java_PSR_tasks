
import java.util.Scanner;
import java.util.ArrayList;

public class AttendanceManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> students = new ArrayList<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            students.add(sc.nextInt());
        }

        int add = sc.nextInt();
        int remove = sc.nextInt();
        int search = sc.nextInt();

        // Add student
        students.add(add);

        System.out.println("Student Added: " + add);

        // Remove student
        if (students.remove(Integer.valueOf(remove))) {
            System.out.println("Student Removed: " + remove);
        }

        // Search student
        if (students.contains(search)) {
            System.out.println("Student " + search + " is Present");
        } else {
            System.out.println("Student " + search + " is Absent");
        }

        System.out.println("Final Attendance: " + students);

        sc.close();
    }
}
