import java.util.*;

class Reservation {
    int pnr;
    String name, trainNo, trainName, classType, date, from, to;

    Reservation(int pnr, String name, String trainNo, String trainName,
                String classType, String date, String from, String to) {
        this.pnr = pnr;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }
}

public class Main {   // 👈 IMPORTANT (Main class)

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Reservation> list = new ArrayList<>();
    static int pnrCounter = 1001;

    public static void main(String[] args) {

        // Login
        System.out.print("Enter Login ID: ");
        String id = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (!id.equals("admin") || !pass.equals("1234")) {
            System.out.println("Invalid Login");
            return;
        }

        System.out.println("Login Successful");

        while (true) {
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            if (ch == 1) reserve();
            else if (ch == 2) cancel();
            else break;
        }
    }

    static void reserve() {
        sc.nextLine();
        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Train Number: ");
        String trainNo = sc.nextLine();

        String trainName = "Express Train";

        System.out.print("Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        Reservation r = new Reservation(
                pnrCounter++, name, trainNo, trainName,
                classType, date, from, to
        );

        list.add(r);
        System.out.println("Reservation Successful");
        System.out.println("PNR Number: " + r.pnr);
    }

    static void cancel() {
        System.out.print("Enter PNR Number: ");
        int pnr = sc.nextInt();

        for (Reservation r : list) {
            if (r.pnr == pnr) {
                System.out.println("Name: " + r.name);
                System.out.println("Train: " + r.trainName);
                System.out.println("From " + r.from + " To " + r.to);

                System.out.print("Confirm Cancellation (yes/no): ");
                String ans = sc.next();

                if (ans.equalsIgnoreCase("yes")) {
                    list.remove(r);
                    System.out.println("Ticket Cancelled");
                }
                return;
            }
        }
        System.out.println("PNR Not Found");
    }
}
