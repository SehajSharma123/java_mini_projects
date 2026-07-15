    //=========================================
    // Search Customer
    //=========================================

    static void searchCustomer() {

        System.out.print("Enter Customer Name to Search : ");
        sc.nextLine();

        String name = sc.nextLine();

        boolean found = false;


        for(Room r : bookings) {


            if(r.customerName.equalsIgnoreCase(name)) {


                System.out.println("\nCustomer Found:");

                r.display();

                found = true;

                break;

            }

        }


        if(!found) {

            System.out.println("Customer Not Found.");

        }


    }




    //=========================================
    // Checkout Customer
    //=========================================

    static void checkoutCustomer() {


        System.out.print("Enter Room Number for Checkout : ");
        int room = sc.nextInt();


        boolean found = false;


        for(int i = 0; i < bookings.size(); i++) {


            if(bookings.get(i).roomNumber == room) {


                bookings.remove(i);


                System.out.println("Checkout Completed Successfully.");


                found = true;

                break;

            }


        }


        if(!found) {


            System.out.println("Room Booking Not Found.");

        }


    }




    //=========================================
    // Calculate Bill
    //=========================================

    static void calculateBill() {


        System.out.print("Enter Room Number : ");
        int room = sc.nextInt();


        boolean found = false;



        for(Room r : bookings) {



            if(r.roomNumber == room) {



                System.out.println("Customer Name : " + r.customerName);

                System.out.println("Total Days    : " + r.days);

                System.out.println("Total Bill    : ₹" + r.bill);



                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Booking Not Found.");


        }


    }
    //=========================================
    // Search Product
    //=========================================

    static void searchProduct() {

        System.out.print("Enter Product ID to Search : ");
        int id = sc.nextInt();

        boolean found = false;


        for(Product p : products) {


            if(p.productId == id) {


                System.out.println("\nProduct Found:");

                p.display();

                found = true;

                break;

            }


        }


        if(!found) {

            System.out.println("Product Not Found.");

        }


    }




    //=========================================
    // Update Stock
    //=========================================

    static void updateStock() {


        System.out.print("Enter Product ID : ");
        int id = sc.nextInt();


        boolean found = false;



        for(Product p : products) {


            if(p.productId == id) {



                System.out.print("Enter New Quantity : ");

                int quantity = sc.nextInt();


                p.quantity = quantity;


                System.out.println("Stock Updated Successfully.");


                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Product Not Found.");


        }


    }





    //=========================================
    // Delete Product
    //=========================================

    static void deleteProduct() {


        System.out.print("Enter Product ID to Delete : ");

        int id = sc.nextInt();


        boolean found = false;



        for(int i = 0; i < products.size(); i++) {



            if(products.get(i).productId == id) {



                products.remove(i);


                System.out.println("Product Deleted Successfully.");


                found = true;

                break;


            }


        }



        if(!found) {


            System.out.println("Product Not Found.");


        }


    }


}


}
