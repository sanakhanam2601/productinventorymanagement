import java.sql.*;
import java.util.Scanner;

public class Attendance {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);
        Statement st = con.createStatement();

        int ch;
        do {
            System.out.println("\n1.Insert 2.Display 3.Search 4.Update attendance 5.Below 75% 6.Above 90% 7.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Attendance ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Student name: ");
                    String name = sc.nextLine();
                    System.out.print("Total classes: ");
                    int total = sc.nextInt();
                    System.out.print("Attended classes: ");
                    int attended = sc.nextInt();
                    double per = (attended * 100.0) / total;

                    PreparedStatement ps = con.prepareStatement("INSERT INTO attendance VALUES(?,?,?,?,?,?)");
                    ps.setInt(1, aid);
                    ps.setInt(2, sid);
                    ps.setString(3, name);
                    ps.setInt(4, total);
                    ps.setInt(5, attended);
                    ps.setDouble(6, per);
                    ps.executeUpdate();
                    System.out.println("Attendance inserted");
                    break;

                case 2:
                    ResultSet rs = st.executeQuery("SELECT * FROM attendance");
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " +
                            rs.getString(3) + " " + rs.getInt(4) + " " +
                            rs.getInt(5) + " " + rs.getDouble(6));
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    sid = sc.nextInt();
                    PreparedStatement ps2 = con.prepareStatement("SELECT * FROM attendance WHERE student_id=?");
                    ps2.setInt(1, sid);
                    rs = ps2.executeQuery();
                    while (rs.next())
                        System.out.println(rs.getInt(1) + " " + rs.getInt(2) + " " +
                            rs.getString(3) + " " + rs.getInt(4) + " " +
                            rs.getInt(5) + " " + rs.getDouble(6));
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    sid = sc.nextInt();
                    PreparedStatement ps3 = con.prepareStatement(
                        "UPDATE attendance SET total_classes=total_classes+1, attended_classes=attended_classes+1, attendance_percentage=(attended_classes+1)*100.0/(total_classes+1) WHERE student_id=?");

                    ps3.setInt(1, sid);
                    System.out.println(ps3.executeUpdate() > 0 ? "Attendance updated" : "Student not found");
                    break;

                case 5:
                    rs = st.executeQuery("SELECT * FROM attendance WHERE attendance_percentage < 75");
                    while (rs.next())
                        System.out.println(rs.getInt(2) + " " + rs.getString(3) + " " + rs.getDouble(6));
                    break;

                case 6:
                    rs = st.executeQuery("SELECT * FROM attendance WHERE attendance_percentage > 90");
                    while (rs.next())
                        System.out.println(rs.getInt(2) + " " + rs.getString(3) + " " + rs.getDouble(6));
                    break;
            }
        } while (ch != 7);

        con.close();
    }
}