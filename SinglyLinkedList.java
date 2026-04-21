package hbs;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        HotelBookingSystem hs = new HotelBookingSystem("Hotel Booking System");
        System.out.println("*** Welcome To " + hs.getName() + " ***");
        int option = 0;
        do {
            try {
                hs.menu();
                option = input.nextInt();
                switch (option) {

                    case 1:
                        hs.addRoom();
                        break;

                    case 2:
                        hs.findPayment();
                        break;

                    case 3:
                        hs.paymentList();
                        break;

                    case 4:
                        hs.customerLine();
                        break;

                    case 5:
                        hs.displayNextCustomer();
                        break;

                    case 6:
                        hs.checkoutNextCustomer();
                        break;

                    case 7:
                        hs.makeReservation();
                        break;

                    case 8:
                        hs.displayAllRoom();
                        break;
                    case 9:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InputMismatchException e) {
                System.err.println("Invalid input");
                input.next();
            }
        } while (option != 9);

    }
}
