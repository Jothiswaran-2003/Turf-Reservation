import java.sql.*;
import java.util.Scanner;

public class TurfDAO {

    Connection con = DBConnection.getConnection();

    // CREATE
    public void addReservation(TurfReservation t) {
        try {
            String query = "INSERT INTO reservations(customer_name, phone, date, time_slot, amount) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, t.getCustomerName());
            ps.setString(2, t.getPhone());
            ps.setString(3, t.getDate());
            ps.setString(4, t.getTimeSlot());
            ps.setDouble(5, t.getAmount());

            ps.executeUpdate();
            System.out.println("Reservation Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewReservations() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM reservations");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("customer_name") + " | " +
                        rs.getString("phone") + " | " +
                        rs.getDate("date") + " | " +
                        rs.getString("time_slot") + " | " +
                        rs.getDouble("amount")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateReservation(int id, double newAmount) {
        try {
            String query = "UPDATE reservations SET amount=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newAmount);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Reservation Updated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteReservation(int id) {
        try {
            String query = "DELETE FROM reservations WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Reservation Deleted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}