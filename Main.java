import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double mark;

    Student(int rollNo, String name, double mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    void display() {
        System.out.println("---------------------------");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
        System.out.println("Grade: " + getGrade());
    }

    String getGrade() {
        if (mark >= 90) return "A";
        else if (mark >= 75) return "B";
        else if (mark >= 60) return "C";
        else if (mark >= 40) return "D";
        else return "Fail";
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Mark: ");
        double mark = sc.nextDouble();

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark!");
            return;
        }

        students.add(new Student(roll, name, mark));
        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number to Search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.println("Student Found!");
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.mark;
        }

        double average = total / students.size();

        System.out.println("Total Students: " + students.size());
        System.out.println("Average Mark: " + average);
    }

    static void findTopper() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.mark > topper.mark) {
                topper = s;
            }
        }

        System.out.println("Class Topper:");
        topper.display();
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Average");
            System.out.println("5. Find Class Topper");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    findTopper();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
