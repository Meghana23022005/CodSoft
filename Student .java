import java.util.ArrayList;
import java.util.Scanner;

// Class to represent a student
class Student {
    private String name;
    private int roll;
    private double grade;

    public Student(String name, int roll, double grade) {
        this.name = name;
        this.roll = roll;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getRoll() { return roll; }
    public double getGrade() { return grade; }
    public void setName(String name) { this.name = name; }
    public void setGrade(double grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "Roll: " + roll + ", Name: " + name + ", Grade: " + grade;
    }
}

// System for managing students
class StudentManagementSystem {
    private ArrayList<Student> students;

    public StudentManagementSystem() {
        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public boolean removeStudent(int roll) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRoll() == roll) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student searchStudent(int roll) {
        for (Student s : students) {
            if (s.getRoll() == roll)
                return s;
        }
        return null;
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }
}

// Main class: Must match file name!
class StudentManagementMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        while (true) {
            System.out.println("\n1. Add Student\n2. Remove Student\n3. Search Student\n4. Display All\n5. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Roll: ");
                    int roll = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter Grade: ");
                    double grade = Double.parseDouble(sc.nextLine().trim());
                    sms.addStudent(new Student(name, roll, grade));
                    System.out.println("Student added.");
                    break;
                case "2":
                    System.out.print("Enter Roll to Remove: ");
                    int rRoll = Integer.parseInt(sc.nextLine().trim());
                    if (sms.removeStudent(rRoll))
                        System.out.println("Student Removed.");
                    else
                        System.out.println("Student Not Found.");
                    break;
                case "3":
                    System.out.print("Enter Roll to Search: ");
                    int sRoll = Integer.parseInt(sc.nextLine().trim());
                    Student s = sms.searchStudent(sRoll);
                    if (s != null)
                        System.out.println(s);
                    else
                        System.out.println("Student Not Found.");
                    break;
                case "4":
                    sms.displayAll();
                    break;
                case "5":
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Option. Try again.");
            }
        }
    }
}
