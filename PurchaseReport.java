import java.sql.*;
import java.util.Scanner;

public class PurchaseReport {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        int ch;
        do {
            System.out.println("\n1.Purchase details 2.Customer order count 3.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    ResultSet rs = st.executeQuery(
                        "SELECT c.customer_name, p.product_name, o.quantity, (p.price*o.quantity) AS total " +
                        "FROM customers c JOIN orders o ON c.customer_id=o.customer_id " +
                        "JOIN products p ON o.product_id=p.product_id");

                    while (rs.next())
                        System.out.println(rs.getString(1) + " " + rs.getString(2) +
                            " " + rs.getInt(3) + " " + rs.getDouble(4));
                    break;

                case 2:
                    rs = st.executeQuery(
                        "SELECT c.customer_name, COUNT(o.order_id) FROM customers c " +
                        "LEFT JOIN orders o ON c.customer_id=o.customer_id " +
                        "GROUP BY c.customer_id, c.customer_name");

                    while (rs.next())
                        System.out.println(rs.getString(1) + " : " + rs.getInt(2) + " orders");
                    break;
            }
        } while (ch != 3);

        con.close();
    }
}