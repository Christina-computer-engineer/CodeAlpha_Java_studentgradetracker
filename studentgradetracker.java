import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;
    String grade;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 80) return "B";
        else if (marks >= 70) return "C";
        else return "F";
    }
}

class StudentManager {
    ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.csv";

    // ADD STUDENT
    public void addStudent(String name, int marks) {
        students.add(new Student(name, marks));
        System.out.println("Student added successfully!");
    }

    // SAVE TO CSV (SAFE)
    public void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                writer.println(s.name + "," + s.marks + "," + s.grade);
            }

            System.out.println("Data saved successfully!");

        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // LOAD FROM CSV (SAFE)
    public void loadData() {
        students.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 3) {
                    String name = data[0];
                    int marks = Integer.parseInt(data[1]);

                    students.add(new Student(name, marks));
                }
            }

            System.out.println("Data loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("No previous data found.");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // REPORT
    public void displayReport() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        System.out.println("\n----- STUDENT REPORT -----");

        for (Student s : students) {
            System.out.println("Name: " + s.name +
                    " | Marks: " + s.marks +
                    " | Grade: " + s.grade);

            total += s.marks;
            highest = Math.max(highest, s.marks);
            lowest = Math.min(lowest, s.marks);
        }

        double avg = (double) total / students.size();

        System.out.println("\n----- SUMMARY -----");
        System.out.println("Total Students: " + students.size());
        System.out.println("Average Marks: " + avg);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }
}

public class studentgradetracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        manager.loadData();

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Report");
            System.out.println("3. Save Data");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();

                    manager.addStudent(name, marks);
                    break;

                case 2:
                    manager.displayReport();
                    break;

                case 3:
                    manager.saveData();
                    break;

                case 4:
                    manager.saveData();
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
