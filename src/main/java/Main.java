import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TurfDAO dao = new TurfDAO();

        while (true) {
            System.out.println("\n--- Turf Reservation System ---");
            System.out.println("1. Add Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Update Reservation");
            System.out.println("4. Delete Reservation");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Time Slot: ");
                    String slot = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();

                    TurfReservation t = new TurfReservation(name, phone, date, slot, amount);
                    dao.addReservation(t);
                    break;

                case 2:
                    dao.viewReservations();
                    break;

                case 3:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Amount: ");
                    double newAmount = sc.nextDouble();

                    dao.updateReservation(uid, newAmount);
                    break;

                case 4:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    dao.deleteReservation(did);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}