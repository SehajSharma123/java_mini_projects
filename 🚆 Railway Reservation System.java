/*
=========================================================
        RAILWAY RESERVATION SYSTEM
=========================================================
Features
1. Book Ticket
2. View Reservations
3. Search Passenger
4. Cancel Ticket
5. Calculate Fare
6. Exit
=========================================================
*/

import java.util.ArrayList;
import java.util.Scanner;


class Passenger {

    int ticketId;
    String passengerName;
    int age;
    String source;
    String destination;
    double fare;


    Passenger(int ticketId, String passengerName, int age,
              String source, String destination) {

        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.age = age;
        this.source = source;
        this.destination = destination;

        this.fare = 500;

    }


    void display() {

        System.out.println("-------------------------------------");
        System.out.println("Ticket ID    : " + ticketId);
        System.out.println("Name         : " + passengerName);
        System.out.println("Age          : " + age);
        System.out.println("Source       : " + source);
        System.out.println("Destination  : " + destination);
        System.out.println("Fare         : ₹" + fare);
        System.out.println("-------------------------------------");

    }

}



public class RailwayReservationSystem {


    static Scanner sc = new Scanner(System.in);

    static ArrayList<Passenger> passengers = new ArrayList<>();



    public static void main(String[] args) {


        int choice;


        do {


            System.out.println("\n=================================");
            System.out.println(" RAILWAY RESERVATION SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Book Ticket");
            System.out.println("2. View Reservations");
            System.out.println("3. Search Passenger");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Calculate Fare");
            System.out.println("6. Exit");

            System.out.println("=================================");


            System.out.print("Enter Choice : ");
            choice = sc.nextInt();



            switch(choice) {


                case 1:
                    bookTicket();
                    break;


                case 2:
                    viewReservations();
                    break;


                case 3:
                    searchPassenger();
                    break;


                case 4:
                    cancelTicket();
                    break;


                case 5:
                    calculateFare();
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
    // Book Ticket
    //=========================================

    static void bookTicket() {


        System.out.print("Enter Ticket ID : ");
        int id = sc.nextInt();


        sc.nextLine();


        System.out.print("Enter Passenger Name : ");
        String name = sc.nextLine();



        System.out.print("Enter Age : ");
        int age = sc.nextInt();


        sc.nextLine();



        System.out.print("Enter Source : ");
        String source = sc.nextLine();



        System.out.print("Enter Destination : ");
        String destination = sc.nextLine();



        passengers.add(new Passenger(id, name, age, source, destination));



        System.out.println("Ticket Booked Successfully.");

    }





    //=========================================
    // View Reservations
    //=========================================

    static void viewReservations() {


        if(passengers.isEmpty()) {


            System.out.println("No Reservations Found.");

            return;

        }



        for(Passenger p : passengers) {


            p.display();


        }


    }
    //=========================================
    // Search Passenger
    //=========================================

    static void searchPassenger() {

        System.out.print("Enter Ticket ID to Search : ");
        int id = sc.nextInt();

        boolean found = false;


        for(Passenger p : passengers) {


            if(p.ticketId == id) {


                System.out.println("\nPassenger Found:");

                p.display();

                found = true;

                break;

            }


        }



        if(!found) {


            System.out.println("Passenger Not Found.");


        }


    }





    //=========================================
    // Cancel Ticket
    //=========================================

    static void cancelTicket() {


        System.out.print("Enter Ticket ID to Cancel : ");

        int id = sc.nextInt();



        boolean found = false;



        for(int i = 0; i < passengers.size(); i++) {



            if(passengers.get(i).ticketId == id) {



                passengers.remove(i);



                System.out.println("Ticket Cancelled Successfully.");



                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Ticket Not Found.");


        }


    }





    //=========================================
    // Calculate Fare
    //=========================================

    static void calculateFare() {


        System.out.print("Enter Ticket ID : ");

        int id = sc.nextInt();



        boolean found = false;



        for(Passenger p : passengers) {



            if(p.ticketId == id) {



                System.out.println("Passenger Name : " + p.passengerName);

                System.out.println("Route          : " 
                + p.source + " to " + p.destination);

                System.out.println("Total Fare     : ₹" + p.fare);



                found = true;

                break;


            }


        }




        if(!found) {


            System.out.println("Ticket Not Found.");


        }


    }


}  
