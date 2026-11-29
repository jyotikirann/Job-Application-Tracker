
import java.sql.*;
import java.util.Scanner;

public class UpdateApplication {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/job_tracker";
        String username = "root";
        String password = "JK15@tit";

        Scanner sc = new Scanner(System.in);

        int id;

        while (true) {
            System.out.print("Enter Application ID: ");
            String input = sc.nextLine().trim();

            try {
                id = Integer.parseInt(input);

                if (id > 0) {
                    break;
                }

                System.out.println("ID must be a positive number!");

            } catch (NumberFormatException e) {
                System.out.println("Invalid ID! Please enter a number.");
            }
        }

        String newStatus;

        while (true) {
            System.out.print("Enter new status (Applied/Interview/Rejected): ");
            newStatus = sc.nextLine().trim();

            if (newStatus.equalsIgnoreCase("Applied") ||
                    newStatus.equalsIgnoreCase("Interview") ||
                    newStatus.equalsIgnoreCase("Rejected")) {

                newStatus = newStatus.substring(0, 1).toUpperCase()
                        + newStatus.substring(1).toLowerCase();
                break;
            }

            System.out.println("Invalid status! Please try again.");
        }

        String query = "UPDATE applications SET status = ? WHERE id = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, newStatus);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Application status updated successfully!");
            } else {
                System.out.println("No application found with this ID.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

