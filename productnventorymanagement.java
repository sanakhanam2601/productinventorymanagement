import java.sql.*;
import java.util.Scanner;

public class productnventorymanagement {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/productinventorymanagement";
        String username = "root";
        String password = "Admin@123";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            while (true) {
                System.out.println("\n1. Insert Product");
                System.out.println("2. Display All Products");
                System.out.println("3. Search Product by ID");
                System.out.println("4. Display Products by Category");
                System.out.println("5. Display Products with Stock Below 10");
                System.out.println("6. Display Total Products");
                System.out.println("7. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter stock quantity: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO products "
                                    + "(product_id, product_name, category, price, stock_quantity) "
                                    + "VALUES (?, ?, ?, ?, ?)");

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, category);
                    ps.setDouble(4, price);
                    ps.setInt(5, stock);

                    ps.executeUpdate();
                    System.out.println("Product inserted successfully!");
                }

                else if (choice == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM products");

                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getDouble(4) + " " +
                                rs.getInt(5));
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM products WHERE product_id = ?");
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getDouble(4) + " " +
                                rs.getInt(5));
                    } else {
                        System.out.println("Products not found.");
                    }
                }

                else if (choice == 4) {
                    sc.nextLine();
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM products WHERE category = ?");
                    ps.setString(1, category);

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getDouble(4) + " " +
                                rs.getInt(5));
                    }
                }

                else if (choice == 5) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                            "SELECT * FROM products WHERE stock_quantity < 10");

                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getDouble(4) + " " +
                                rs.getInt(5));
                    }
                }

                else if (choice == 6) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                            "SELECT COUNT(*) FROM products");

                    if (rs.next()) {
                        System.out.println("Total products: " + rs.getInt(1));
                    }
                }

                else if (choice == 7) {
                    System.out.println("Exiting application.");
                    con.close();
                    sc.close();
                    break;
                }

                else {
                    System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}