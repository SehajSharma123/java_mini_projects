/*
=========================================================
           STUDENT MANAGEMENT SYSTEM
               PART - 1
=========================================================
Features
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int age;
    String course;
    double marks;

    Student(int rollNo, String name, int age, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    void display() {

        System.out.println("---------------------------------------");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Course  : " + course);
        System.out.println("Marks   : " + marks);
        System.out.println("---------------------------------------");

    }

}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("=================================");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch(choice){

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        }while(choice!=6);

    }

    //==============================================
    // Add Student
    //==============================================

    static void addStudent(){

        System.out.print("Enter Roll No : ");
        int roll=sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name : ");
        String name=sc.nextLine();

        System.out.print("Enter Age : ");
        int age=sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Course : ");
        String course=sc.nextLine();

        System.out.print("Enter Marks : ");
        double marks=sc.nextDouble();

        students.add(new Student(roll,name,age,course,marks));

        System.out.println("Student Added Successfully.");

    }

    //==============================================
    // View Students
    //==============================================

    static void viewStudents(){

        if(students.isEmpty()){

            System.out.println("No Student Found.");
            return;

        }

        for(Student s:students){

            s.display();

        }

    }
      //==============================================
    // Search Student
    //==============================================

    static void searchStudent() {

        System.out.print("Enter Roll Number to Search: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.rollNo == roll) {

                System.out.println("\nStudent Found:");
                s.display();
                found = true;
                break;

            }

        }

        if (!found) {

            System.out.println("Student Not Found.");

        }

    }

    //==============================================
    // Update Student
    //==============================================

    static void updateStudent() {

        System.out.print("Enter Roll Number to Update: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.rollNo == roll) {

                sc.nextLine();

                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Age: ");
                s.age = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Course: ");
                s.course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                s.marks = sc.nextDouble();

                System.out.println("Student Updated Successfully.");

                found = true;
                break;

            }

        }

        if (!found) {

            System.out.println("Student Not Found.");

        }

    }

    //==============================================
    // Delete Student
    //==============================================

    static void deleteStudent() {

        System.out.print("Enter Roll Number to Delete: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.rollNo == roll) {

                students.remove(s);

                System.out.println("Student Deleted Successfully.");

                found = true;
                break;

            }

        }

        if (!found) {

            System.out.println("Student Not Found.");

        }

    }

