import java.sql.*;
import java.util.Scanner;

public class EmployeeReport {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        int ch;
        do {
            System.out.println("\n1.Department employees 2.Department count 3.Average salary 4.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM employee WHERE department=?");
                    ps.setString(1, dept);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                            rs.getString(3) + " " + rs.getDouble(4));
                    break;

                case 2:
                    rs = st.executeQuery("SELECT department, COUNT(*) FROM employee GROUP BY department");
                    while (rs.next())
                        System.out.println(rs.getString(1) + " : " + rs.getInt(2));
                    break;

                case 3:
                    rs = st.executeQuery("SELECT AVG(salary) FROM employee");
                    rs.next();
                    System.out.println("Average salary: " + rs.getDouble(1));
                    break;
            }
        } while (ch != 4);

        con.close();
    }
}