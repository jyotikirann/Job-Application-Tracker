import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/job_tracker";
        String username = "root";
        String password = "JK15@tit";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter application status (Applied/Interview/Rejected): ");
        String searchStatus = sc.nextLine();

        String query = "SELECT * FROM applications WHERE status = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, searchStatus);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Matching Applications ---");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("Company: " + rs.getString("company_name"));
                System.out.println("Role: " + rs.getString("job_role"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No applications found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}