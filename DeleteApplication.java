
import java.sql.*;
import java.util.Scanner;

public class DeleteApplication {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/job_tracker";
        String username = "root";
        String password = "JK15@tit";

        Scanner sc = new Scanner(System.in);

        int id;

        while (true) {
            System.out.print("Enter Application ID to delete: ");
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

        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.next();

        if (confirm.equalsIgnoreCase("yes")) {

            String query = "DELETE FROM applications WHERE id = ?";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("Application deleted successfully!");
                } else {
                    System.out.println("No application found with this ID.");
                }

                con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("Deletion cancelled.");
        }

    }
}
