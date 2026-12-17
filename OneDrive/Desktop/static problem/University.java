class Student {

    int studentId;
    String studentName;

    static int totalStudents = 0;

    Student(int id, String name) {
        studentId = id;
        studentName = name;

        totalStudents++;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("----------------------");
    }

    static void displayTotalStudents() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class University {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Nandhini");
        Student s2 = new Student(102, "Rahul");
        Student s3 = new Student(103, "Priya");
        Student s4 = new Student(104, "Arun");

        System.out.println("UNIVERSITY STUDENT DETAILS");
        System.out.println("==========================");

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        Student.displayTotalStudents();
    }
}