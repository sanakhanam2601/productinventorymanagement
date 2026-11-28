import java.sql.*;
import java.util.Scanner;

public class UpdateCustomer {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM customer WHERE customer_id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Email: " + rs.getString(3));
            System.out.println("Phone: " + rs.getString(4));

            System.out.print("Enter new email: ");
            String email = sc.nextLine();
            System.out.print("Enter new phone: ");
            String phone = sc.nextLine();

            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE customer SET email=?, phone=? WHERE customer_id=?");
            ps2.setString(1, email);
            ps2.setString(2, phone);
            ps2.setInt(3, id);
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement(
                "SELECT * FROM customer WHERE customer_id=?");
            ps3.setInt(1, id);
            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next())
                System.out.println("Updated Email: " + rs2.getString(3) +
                    "\nUpdated Phone: " + rs2.getString(4));
        } else {
            System.out.println("Customer not found");
        }

        con.close();
    }
}
