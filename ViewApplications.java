
import java.sql.*;
import java.time.format.DateTimeFormatter;

public class ViewApplications {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/job_tracker";
        String username = "root";
        String password = "JK15@tit";

        String query = "SELECT * FROM applications";

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== ALL JOB APPLICATIONS =====");

            while (rs.next()) {

                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Company: " + rs.getString("company_name"));
                System.out.println("Job Role: " + rs.getString("job_role"));
                System.out.println("Location: " + rs.getString("location"));

                java.sql.Date appDate = rs.getDate("application_date");

                String formattedDate = (appDate == null)
                        ? "Not provided"
                        : appDate.toLocalDate().format(
                        DateTimeFormatter.ofPattern("dd-MM-yyyy"));

                System.out.println("Application Date: " + formattedDate);
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("------------------------------");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
