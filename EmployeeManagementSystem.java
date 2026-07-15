/*
=========================================================
          EMPLOYEE MANAGEMENT SYSTEM
=========================================================
Features
1. Add Employee
2. View Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;

    }

    void display() {

        System.out.println("-------------------------------------");
        System.out.println("Employee ID   : " + id);
        System.out.println("Employee Name : " + name);
        System.out.println("Department    : " + department);
        System.out.println("Salary        : ₹" + salary);
        System.out.println("-------------------------------------");

    }

}


public class EmployeeManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Employee> employees = new ArrayList<>();


    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("=================================");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();


            switch(choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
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
    // Add Employee
    //=========================================

    static void addEmployee() {


        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();


        System.out.print("Enter Department : ");
        String department = sc.nextLine();


        System.out.print("Enter Salary : ");
        double salary = sc.nextDouble();


        employees.add(new Employee(id, name, department, salary));


        System.out.println("Employee Added Successfully.");

    }



    //=========================================
    // View Employees
    //=========================================

    static void viewEmployees() {


        if(employees.isEmpty()) {

            System.out.println("No Employee Found.");
            return;

        }


        for(Employee e : employees) {

            e.display();

        }


    }
     //=========================================
    // Search Employee
    //=========================================

    static void searchEmployee() {

        System.out.print("Enter Employee ID to Search : ");
        int id = sc.nextInt();

        boolean found = false;


        for(Employee e : employees) {


            if(e.id == id) {

                System.out.println("\nEmployee Found:");
                e.display();

                found = true;
                break;

            }

        }


        if(!found) {

            System.out.println("Employee Not Found.");

        }

    }



    //=========================================
    // Update Employee
    //=========================================

    static void updateEmployee() {


        System.out.print("Enter Employee ID to Update : ");
        int id = sc.nextInt();


        boolean found = false;


        for(Employee e : employees) {


            if(e.id == id) {


                sc.nextLine();


                System.out.print("Enter New Name : ");
                e.name = sc.nextLine();


                System.out.print("Enter New Department : ");
                e.department = sc.nextLine();


                System.out.print("Enter New Salary : ");
                e.salary = sc.nextDouble();


                System.out.println("Employee Updated Successfully.");


                found = true;
                break;

            }

        }


        if(!found) {

            System.out.println("Employee Not Found.");

        }


    }




    //=========================================
    // Delete Employee
    //=========================================

    static void deleteEmployee() {


        System.out.print("Enter Employee ID to Delete : ");
        int id = sc.nextInt();


        boolean found = false;


        for(int i = 0; i < employees.size(); i++) {


            if(employees.get(i).id == id) {


                employees.remove(i);


                System.out.println("Employee Deleted Successfully.");


                found = true;
                break;

            }

        }


        if(!found) {


            System.out.println("Employee Not Found.");


        }


    }


} 
