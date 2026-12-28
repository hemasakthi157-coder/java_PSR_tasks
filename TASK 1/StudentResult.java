
import java.util.Scanner;

class Student {
    private int rollNumber;
    private String name;
    private int marks;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    int getMarks() {
        return marks;
    }

    void display() {
        String grade;

        if (marks >= 90) {
            grade = "A";
        } else if (marks >= 75) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + getMarks());
        System.out.println("Grade: " + grade);
    }
}

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        int marks = sc.nextInt();

        Student s = new Student(roll, name);

        s.setMarks(marks);
        s.display();

        sc.close();
    }
}

