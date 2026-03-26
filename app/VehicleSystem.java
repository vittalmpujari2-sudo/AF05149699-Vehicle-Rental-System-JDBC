package app;

import java.sql.*;
import java.util.Scanner;

public class VehicleSystem {

    Scanner sc = new Scanner(System.in);
    Connection con = DBConnection.getConnection();

    // 1. ADD VEHICLE
    public void addVehicle() {
        try {
            System.out.print("Enter vehicle name: ");
            String name = sc.next();

            System.out.print("Enter type (Car/Bike): ");
            String type = sc.next();

            String q = "INSERT INTO vehicles(name,type,status) VALUES(?, ?, 'Available')";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.executeUpdate();

            System.out.println("Vehicle added!");
        } catch (Exception e) {
            System.out.println("Error adding vehicle");
        }
    }

    // 2. VIEW AVAILABLE VEHICLES
    public void viewAvailable() {
        try {
            String q = "SELECT * FROM vehicles WHERE status='Available'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: " + rs.getInt("vehicle_id") +
                    " | Name: " + rs.getString("name") +
                    " | Type: " + rs.getString("type")
                );
            }

            if (!found) {
                System.out.println("No vehicles available!");
            }

        } catch (Exception e) {
            System.out.println("Error");
        }
    }

    // 3. RENT VEHICLE
    public void rentVehicle() {
        try {
            System.out.print("Enter vehicle ID: ");
            int id = sc.nextInt();

            String check = "SELECT * FROM vehicles WHERE vehicle_id=? AND status='Available'";
            PreparedStatement ps = con.prepareStatement(check);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String update = "UPDATE vehicles SET status='Rented' WHERE vehicle_id=?";
                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1, id);
                ps2.executeUpdate();

                System.out.println("Vehicle rented successfully!");
            } else {
                System.out.println("Vehicle not available!");
            }

        } catch (Exception e) {
            System.out.println("Error renting vehicle");
        }
    }

    // 4. RETURN VEHICLE
    public void returnVehicle() {
        try {
            System.out.print("Enter vehicle ID: ");
            int id = sc.nextInt();

            String check = "SELECT * FROM vehicles WHERE vehicle_id=? AND status='Rented'";
            PreparedStatement ps = con.prepareStatement(check);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String update = "UPDATE vehicles SET status='Available' WHERE vehicle_id=?";
                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1, id);
                ps2.executeUpdate();

                System.out.println("Vehicle returned successfully!");
            } else {
                System.out.println("Invalid vehicle or not rented!");
            }

        } catch (Exception e) {
            System.out.println("Error returning vehicle");
        }
    }

    // 5. VIEW RENTED VEHICLES
    public void viewRented() {
        try {
            String q = "SELECT * FROM vehicles WHERE status='Rented'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: " + rs.getInt("vehicle_id") +
                    " | Name: " + rs.getString("name") +
                    " | Type: " + rs.getString("type")
                );
            }

            if (!found) {
                System.out.println("No rented vehicles!");
            }

        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}