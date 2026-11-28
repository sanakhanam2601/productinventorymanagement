import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        int ch;
        do {
            System.out.println("\n1.Insert 2.Display 3.Search 4.Unpaid 5.More than 200 units 6.Update payment 7.Unpaid total 8.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Bill ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Units: ");
                    int units = sc.nextInt();
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Status: ");
                    String status = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement("INSERT INTO electricity_bills VALUES(?,?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setInt(3, units);
                    ps.setDouble(4, amount);
                    ps.setString(5, status);
                    ps.executeUpdate();
                    System.out.println("Bill inserted");
                    break;

                case 2:
                    ResultSet rs = st.executeQuery("SELECT * FROM electricity_bills");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getDouble(4) + " " + rs.getString(5));
                    break;

                case 3:
                    System.out.print("Enter bill ID: ");
                    id = sc.nextInt();
                    rs = st.executeQuery("SELECT * FROM electricity_bills WHERE bill_id=" + id);
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getDouble(4) + " " + rs.getString(5));
                    break;

                case 4:
                    rs = st.executeQuery("SELECT * FROM electricity_bills WHERE payment_status='Unpaid'");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(4));
                    break;

                case 5:
                    rs = st.executeQuery("SELECT * FROM electricity_bills WHERE units_consumed > 200");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
                    break;

                case 6:
                    System.out.print("Enter bill ID: ");
                    id = sc.nextInt();
                    PreparedStatement ps2 = con.prepareStatement("UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?");
                    ps2.setInt(1, id);
                    int rows = ps2.executeUpdate();
                    System.out.println(rows > 0 ? "Payment updated" : "Bill not found");
                    break;

                case 7:
                    rs = st.executeQuery("SELECT SUM(amount) FROM electricity_bills WHERE payment_status='Unpaid'");
                    rs.next();
                    System.out.println("Total unpaid amount: " + rs.getDouble(1));
                    break;
            }
        } while (ch != 8);

        con.close();
    }
}