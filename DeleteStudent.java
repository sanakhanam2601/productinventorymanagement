import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {
    public static void main(String[] args) throws Exception {
      Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");

        Statement st = con.createStatement();
        Scanner sc = new Scanner(System.in);

        ResultSet rs = st.executeQuery("SELECT * FROM student");
        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?");
        ps.setInt(1, id);

        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student deleted");
        else
            System.out.println("No record deleted");

        rs = st.executeQuery("SELECT * FROM student");
        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));

        con.close();
    }
}