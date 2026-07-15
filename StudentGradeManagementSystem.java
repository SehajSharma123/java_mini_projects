/*
=========================================================
       STUDENT GRADE MANAGEMENT SYSTEM
=========================================================
Features
1. Add Student Marks
2. View Student Records
3. Search Student
4. Calculate Grade
5. Delete Record
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;


class StudentGrade {

    int rollNo;
    String name;
    int marks;


    StudentGrade(int rollNo, String name, int marks) {

        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;

    }


    String calculateGrade() {


        if(marks >= 90) {

            return "A+";

        }
        else if(marks >= 80) {

            return "A";

        }
        else if(marks >= 70) {

            return "B+";

        }
        else if(marks >= 60) {

            return "B";

        }
        else if(marks >= 50) {

            return "C";

        }
        else {

            return "Fail";

        }

    }


    void display() {

        System.out.println("------------------------------------");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Marks       : " + marks);
        System.out.println("Grade       : " + calculateGrade());
        System.out.println("------------------------------------");

    }

}




public class StudentGradeManagementSystem {


    static Scanner sc = new Scanner(System.in);

    static ArrayList<StudentGrade> students = new ArrayList<>();



    public static void main(String[] args) {


        int choice;


        do {


            System.out.println("\n=================================");
            System.out.println(" STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Grade");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("=================================");


            System.out.print("Enter Choice : ");
            choice = sc.nextInt();



            switch(choice) {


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
                    calculateGrade();
                    break;


                case 5:
                    deleteStudent();
                    break;


                case 6:
                    System.out.println("Thank You...");
                    break;


                default:
                    System.out.println("Invalid Choice!");

            }



        } while(choice != 6);



    }




    //=========================================
    // Add Student
    //=========================================

    static void addStudent() {


        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();


        sc.nextLine();


        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();



        System.out.print("Enter Marks : ");
        int marks = sc.nextInt();



        students.add(new StudentGrade(roll, name, marks));


        System.out.println("Student Added Successfully.");

    }





    //=========================================
    // View Students
    //=========================================

    static void viewStudents() {


        if(students.isEmpty()) {


            System.out.println("No Records Found.");

            return;

        }



        for(StudentGrade s : students) {


            s.display();


        }


    }
     //=========================================
    // Search Student
    //=========================================

    static void searchStudent() {

        System.out.print("Enter Roll Number to Search : ");
        int roll = sc.nextInt();

        boolean found = false;


        for(StudentGrade s : students) {


            if(s.rollNo == roll) {


                System.out.println("\nStudent Found:");

                s.display();

                found = true;

                break;

            }


        }


        if(!found) {

            System.out.println("Student Not Found.");

        }


    }




    //=========================================
    // Calculate Grade
    //=========================================

    static void calculateGrade() {


        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();


        boolean found = false;



        for(StudentGrade s : students) {



            if(s.rollNo == roll) {


                System.out.println("Student Name : " + s.name);
                System.out.println("Marks       : " + s.marks);
                System.out.println("Grade       : " + s.calculateGrade());


                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Student Not Found.");


        }


    }





    //=========================================
    // Delete Student
    //=========================================

    static void deleteStudent() {


        System.out.print("Enter Roll Number to Delete : ");

        int roll = sc.nextInt();



        boolean found = false;



        for(int i = 0; i < students.size(); i++) {



            if(students.get(i).rollNo == roll) {



                students.remove(i);



                System.out.println("Student Record Deleted Successfully.");



                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Student Not Found.");


        }


    }


}
