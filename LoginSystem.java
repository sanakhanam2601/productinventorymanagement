import java.sql.*;
import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db", "root", "Admin@123");
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Register 2.Login");
        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1) {
            System.out.print("User ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Username: ");
            String name = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();

            PreparedStatement ps = con.prepareStatement("INSERT INTO users VALUES(?,?,?,?)");
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, pass);
            ps.setString(4, email);
            ps.executeUpdate();
            System.out.println("Registration successful");
        }
        else if (ch == 2) {
            System.out.print("Username: ");
            String name = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, name);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next())
                System.out.println("Login successful");
            else
                System.out.println("Invalid credentials");
        }

        con.close();
    }
}