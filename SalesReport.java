import java.sql.*;
import java.util.Scanner;

public class SalesReport {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        int ch;
        do {
            System.out.println("\n1.Display 2.Total revenue 3.Average 4.Highest 5.Lowest 6.Count 7.Search date 8.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    ResultSet rs = st.executeQuery("SELECT * FROM sales");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                            rs.getDouble(3) + " " + rs.getDate(4));
                    break;

                case 2:
                    rs = st.executeQuery("SELECT SUM(amount) FROM sales");
                    rs.next();
                    System.out.println("Total revenue: " + rs.getDouble(1));
                    break;

                case 3:
                    rs = st.executeQuery("SELECT AVG(amount) FROM sales");
                    rs.next();
                    System.out.println("Average: " + rs.getDouble(1));
                    break;

                case 4:
                    rs = st.executeQuery("SELECT MAX(amount) FROM sales");
                    rs.next();
                    System.out.println("Highest sale: " + rs.getDouble(1));
                    break;

                case 5:
                    rs = st.executeQuery("SELECT MIN(amount) FROM sales");
                    rs.next();
                    System.out.println("Lowest sale: " + rs.getDouble(1));
                    break;

                case 6:
                    rs = st.executeQuery("SELECT COUNT(*) FROM sales");
                    rs.next();
                    System.out.println("Total transactions: " + rs.getInt(1));
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM sales WHERE sale_date=?");
                    ps.setString(1, date);
                    rs = ps.executeQuery();

                    boolean found = false;
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                            " " + rs.getDouble(3) + " " + rs.getDate(4));
                        found = true;
                    }
                    if (!found)
                        System.out.println("No sales found");
                    break;
            }
        } while (ch != 8);

        con.close();
    }
}