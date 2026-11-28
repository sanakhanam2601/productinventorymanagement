import java.sql.*;
import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentmarksmanagement";
        String username = "root";
        String password = "Admin@123";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            while (true) {
                System.out.println("\n1. Insert Marks");
                System.out.println("2. Display All Marks");
                System.out.println("3. Search Marks by Student ID");
                System.out.println("4. Display Students Scored Above 80");
                System.out.println("5. Display Failed Students");
                System.out.println("6. Update Marks");
                System.out.println("7. Display Highest Marks");
                System.out.println("8. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter mark ID: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter student ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter result: ");
                    String result = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO student_marks VALUES (?, ?, ?, ?, ?)");

                    ps.setInt(1, markId);
                    ps.setInt(2, studentId);
                    ps.setString(3, subject);
                    ps.setInt(4, marks);
                    ps.setString(5, result);

                    ps.executeUpdate();
                    System.out.println("Marks inserted successfully!");
                }

                else if (choice == 2) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM student_marks");

                    if (!rs.isBeforeFirst()) {
                        System.out.println("No records found.");
                    } else {
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getInt(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getInt(4) + " " +
                                    rs.getString(5));
                        }
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter student ID: ");
                    int studentId = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM student_marks WHERE student_id = ?");
                    ps.setInt(1, studentId);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        do {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getInt(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getInt(4) + " " +
                                    rs.getString(5));
                        } while (rs.next());
                    } else {
                        System.out.println("Student marks not found.");
                    }
                }

                else if (choice == 4) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                            "SELECT * FROM student_marks WHERE marks > 80");

                    if (!rs.isBeforeFirst()) {
                        System.out.println("No students scored above 80.");
                    } else {
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getInt(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getInt(4) + " " +
                                    rs.getString(5));
                        }
                    }
                }

                else if (choice == 5) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                            "SELECT * FROM student_marks WHERE marks < 35");

                    if (!rs.isBeforeFirst()) {
                        System.out.println("No failed students found.");
                    } else {
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " +
                                    rs.getInt(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getInt(4) + " " +
                                    rs.getString(5));
                        }
                    }
                }

                else if (choice == 6) {
                    System.out.print("Enter mark ID: ");
                    int markId = sc.nextInt();

                    System.out.print("Enter new marks: ");
                    int marks = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE student_marks SET marks = ? WHERE mark_id = ?");
                    ps.setInt(1, marks);
                    ps.setInt(2, markId);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Marks updated successfully!");
                    } else {
                        System.out.println("Record not found.");
                    }
                }

                else if (choice == 7) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                            "SELECT MAX(marks) FROM student_marks");

                    if (rs.next()) {
                        System.out.println("Highest marks: " + rs.getInt(1));
                    }
                }

                else if (choice == 8) {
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