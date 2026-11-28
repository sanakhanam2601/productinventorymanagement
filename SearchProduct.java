import java.sql.*;
import java.util.Scanner;

public class SearchProduct {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter minimum price: ");
        double min = sc.nextDouble();

        System.out.print("Enter maximum price: ");
        double max = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement(
            "SELECT product_name, price FROM product WHERE price BETWEEN ? AND ?");
        ps.setDouble(1, min);
        ps.setDouble(2, max);

        ResultSet rs = ps.executeQuery();
        boolean found = false;

        while (rs.next()) {
            System.out.println(rs.getString(1) + " " + rs.getDouble(2));
            found = true;
        }

        if (!found)
            System.out.println("No products available in this price range");

        con.close();
    }
}