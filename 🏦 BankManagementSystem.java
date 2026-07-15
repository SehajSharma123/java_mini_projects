/*
=========================================================
            BANK MANAGEMENT SYSTEM
=========================================================
Features
1. Create Account
2. View Account
3. Deposit Money
4. Withdraw Money
5. Search Account
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;

class Account {

    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {

        System.out.println("-----------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + holderName);
        System.out.println("Balance        : ₹" + balance);
        System.out.println("-----------------------------------");

    }

}

public class BankManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Search Account");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    createAccount();
                    break;

                case 2:
                    viewAccounts();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    searchAccount();
                    break;

                case 6:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while(choice != 6);

    }

    //=========================================
    // Create Account
    //=========================================

    static void createAccount(){

        System.out.print("Enter Account Number : ");
        int number = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Account Holder Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();

        accounts.add(new Account(number,name,balance));

        System.out.println("Account Created Successfully.");

    }

    //=========================================
    // View Accounts
    //=========================================

    static void viewAccounts(){

        if(accounts.isEmpty()){

            System.out.println("No Accounts Found.");
            return;

        }

        for(Account a : accounts){

            a.display();

        }

    }
  /*
=========================================================
            BANK MANAGEMENT SYSTEM
=========================================================
Features
1. Create Account
2. View Account
3. Deposit Money
4. Withdraw Money
5. Search Account
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;

class Account {

    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {

        System.out.println("-----------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + holderName);
        System.out.println("Balance        : ₹" + balance);
        System.out.println("-----------------------------------");

    }

}

public class BankManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Search Account");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    createAccount();
                    break;

                case 2:
                    viewAccounts();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    searchAccount();
                    break;

                case 6:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while(choice != 6);

    }

    //=========================================
    // Create Account
    //=========================================

    static void createAccount(){

        System.out.print("Enter Account Number : ");
        int number = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Account Holder Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();

        accounts.add(new Account(number,name,balance));

        System.out.println("Account Created Successfully.");

    }

    //=========================================
    // View Accounts
    //=========================================

    static void viewAccounts(){

        if(accounts.isEmpty()){

            System.out.println("No Accounts Found.");
            return;

        }

        for(Account a : accounts){

            a.display();

        }

    }
