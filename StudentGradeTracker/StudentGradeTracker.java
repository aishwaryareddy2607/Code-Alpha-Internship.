import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        int rollNo;
        double marks;

        Student(String name, int rollNo, double marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Statistics");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter roll number: ");
                    int roll;
                    try {
                        roll = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid roll number.");
                        break;
                    }

                    boolean exists = false;
                    for (Student s : students) {
                        if (s.rollNo == roll) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Roll number already exists.");
                        break;
                    }

                    System.out.print("Enter marks (0-100): ");
                    double marks;
                    try {
                        marks = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid marks.");
                        break;
                    }

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    students.add(new Student(name, roll, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(
                                "Name: " + s.name +
                                ", Roll No: " + s.rollNo +
                                ", Marks: " + s.marks
                            );
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                        break;
                    }

                    double total = 0;
                    Student highest = students.get(0);
                    Student lowest = students.get(0);

                    for (Student s : students) {
                        total += s.marks;

                        if (s.marks > highest.marks) {
                            highest = s;
                        }

                        if (s.marks < lowest.marks) {
                            lowest = s;
                        }
                    }

                    System.out.printf("Average Marks: %.2f%n",
                        total / students.size());

                    System.out.println("Highest: " +
                        highest.name + " - " + highest.marks);

                    System.out.println("Lowest: " +
                        lowest.name + " - " + lowest.marks);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}