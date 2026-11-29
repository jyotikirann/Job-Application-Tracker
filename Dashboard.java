
import java.sql.*;

public class Dashboard {
    public static void main(String[] args) {



        String query = """
                SELECT
                    COUNT(*) AS total,
                    SUM(CASE WHEN status = 'Applied' THEN 1 ELSE 0 END) AS applied,
                    SUM(CASE WHEN status = 'Interview' THEN 1 ELSE 0 END) AS interview,
                    SUM(CASE WHEN status = 'Rejected' THEN 1 ELSE 0 END) AS rejected
                FROM applications
                """;

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                System.out.println("\n===== JOB APPLICATION DASHBOARD =====");
                System.out.println("Total Applications: " + rs.getInt("total"));
                System.out.println("Applied: " + rs.getInt("applied"));
                System.out.println("Interview: " + rs.getInt("interview"));
                System.out.println("Rejected: " + rs.getInt("rejected"));
                System.out.println("=====================================");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

