package hbs;

import java.util.Scanner;

public class HotelBookingSystem {

    BinaryTree<Room> rooms;

    SinglyLinkedList<Payment> payments;

    LLQueue<Reservation> reservations;
    Scanner input;
    private String name;

    public HotelBookingSystem(String name) {
        this.name = name;

        rooms = new BinaryTree<>();
        payments = new SinglyLinkedList<>();
        input = new Scanner(System.in);
        reservations = new LLQueue<>();
        fillDate();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void menu() {
        System.out.print("\n"
                + "1. Add room\n"
                + "2. Find payment\n"
                + "3. Display payment List\n"
                + "4. Customer Queue\n"
                + "5. Display Next Customer\n"
                + "6. Check out Next Customer\n"
                + "7. Make Reservation\n"
                + "8. Display all rooms\n"
                + "9. Exit\n"
                + ">> ");
    }

    //---------Customer Line/Queue----------
    public void customerLine() {
        if (reservations.isEmpty()) {
            System.out.println("No customers in the line");
        } else {
            int size = (int) reservations.size();
            System.out.print("[First]  ");
            for (int i = 0; i < size; i++) {
                Reservation res = reservations.dequeue();
                System.out.print(res.getCustomer().getName() + " <---- ");
                reservations.enqueue(res);
            }//end loop
            System.out.println("[End]");
        }
    }

    public void displayNextCustomer() {
        if (reservations.isEmpty()) {
            System.out.println("No customers in the line.");
        } else {
            Reservation res = reservations.first();
            String customerName = res.getCustomer().getName();
            System.out.println("The next customer in the line is '" + customerName + "'");
        }
    }

    public void checkoutNextCustomer() {
        if (reservations.isEmpty()) {
            System.out.println("No customers in the line.");
        } else {
            Reservation res = reservations.dequeue();
            String customerName = res.getCustomer().getName();
            System.out.println("cashier is checking out '" + customerName + "' reservation right now.");
            int id = res.getReservationId();

            res.display();

            Payment pa = payments.searchPayment(id);

            pa.setIsProcessed(true);
            pa.display();

            System.out.println("The line has been updated!");
            displayNextCustomer();
        }
    }

    //Reservation
    public void makeReservation() {

        System.out.print("Enter customer id: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Enter customer name: ");
        String name = input.nextLine();
        Customer customer = new Customer(id, name);

        rooms.Display();

        System.out.print("Enter room id: ");
        int idRoom = input.nextInt();

        Room room = rooms.searchById(idRoom);
        if (room != null) {
            System.out.print("Enter stay duration: ");
            int number = input.nextInt();
            Reservation res = new Reservation(customer, room, number);

            Payment e = new Payment(res.getReservationId(), res.calcTotalPrice());

            payments.addLast(e);
            System.out.println("Reservation id:" + res.getReservationId());
            System.out.println("The reservation has been successfully registered.");

        }

    }

    public void findPayment() {

        System.out.println("Enter reservation id: ");
        int id = input.nextInt();
        Payment p = payments.searchPayment(id);
        if (p != null) {
            p.display();
        } else {
            System.out.println("Invalid id reservation");
        }
    }

    public void addRoom() {

        System.out.print("1. Standard\n"
                + "2. Suite \n"
                + " select type: ");

        int type = input.nextInt();
        System.out.println("Enter price per night: ");
        double pricePerNight = input.nextDouble();

        if (type == 1) {
            System.out.println("Enter bed type: ");
            String bedType = input.next();

            StandardRoom room = new StandardRoom(pricePerNight, bedType);

            rooms.addRoom(room);
        } else if (type == 2) {
            System.out.println("Has Living Room: (Yes or No)");
            String answer = input.next();
            boolean hasLivingRoom = false;
            if (answer.equals("Yes")) {
                hasLivingRoom = true;
            }
            SuiteRoom room = new SuiteRoom(pricePerNight, hasLivingRoom);
            rooms.addRoom(room);

        } else {
            System.out.println("Invalid type");
            return;
        }

        System.out.println("The room has been added successfully ...");
    }

    public void displayAllRoom() {
        rooms.Display();
    }

    public void paymentList() {
        payments.printPayment();
    }

    public void fillDate() {
        SuiteRoom s1 = new SuiteRoom(200.0, true);
        SuiteRoom s2 = new SuiteRoom(250.0, true);
        SuiteRoom s3 = new SuiteRoom(180.0, false);
        StandardRoom s4 = new StandardRoom(100.0, "Queen");
        StandardRoom s5 = new StandardRoom(150.0, "King");
        StandardRoom s6 = new StandardRoom(120.0, "Twin");

        rooms.addRoot(s1);
        rooms.addRoom(s2);
        rooms.addRoom(s3);
        rooms.addRoom(s4);
        rooms.addRoom(s5);
        rooms.addRoom(s6);

        Reservation res = new Reservation(new Customer(111, "Ghala"), s1, 2);
        Reservation res2 = new Reservation(new Customer(222, "Nourah"), s1, 3);
        Reservation res3 = new Reservation(new Customer(333, "Nada"), s1, 1);
        reservations.enqueue(res);
        reservations.enqueue(res2);
        reservations.enqueue(res3);
        Payment e1 = new Payment(res.getReservationId(), res.calcTotalPrice());
        Payment e2 = new Payment(res2.getReservationId(), res2.calcTotalPrice());
        Payment e3 = new Payment(res3.getReservationId(), res3.calcTotalPrice());
        payments.addLast(e1);
        payments.addLast(e2);
        payments.addLast(e3);

    }
}
