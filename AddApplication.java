
import java.sql.*;
import java.util.Scanner;

public class AddApplication {
    public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);

        String company;

        while (true) {
            System.out.print("Enter Company Name: ");
            company = sc.nextLine().trim();

            if (!company.isEmpty()) {
                break;
            }

            System.out.println("Company name cannot be empty! Try again.");
        }

        String role;

        while (true) {
            System.out.print("Enter Job Role: ");
            role = sc.nextLine().trim();

            if (!role.isEmpty()) {
                break;
            }

            System.out.println("Job role cannot be empty! Try again.");
        }

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        java.sql.Date applicationDate;

        while (true) {
            System.out.print("Enter Application Date (DD-MM-YYYY): ");
            String dateInput = sc.nextLine().trim();

            try {
                java.text.SimpleDateFormat sdf =
                        new java.text.SimpleDateFormat("dd-MM-yyyy");

                sdf.setLenient(false);

                java.util.Date parsedDate = sdf.parse(dateInput);

                applicationDate = new java.sql.Date(parsedDate.getTime());
                break;

            } catch (java.text.ParseException e) {
                System.out.println("Invalid date! Use DD-MM-YYYY (example: 28-11-2026).");
            }
        }

        String status;

        while (true) {
            System.out.print("Enter Status (Applied/Interview/Rejected): ");
            status = sc.nextLine().trim();

            if (status.equalsIgnoreCase("Applied") ||
                    status.equalsIgnoreCase("Interview") ||
                    status.equalsIgnoreCase("Rejected")) {

                status = status.substring(0, 1).toUpperCase()
                        + status.substring(1).toLowerCase();
                break;
            }

            System.out.println("Invalid status! Please enter Applied, Interview, or Rejected.");
        }

        String query = "INSERT INTO applications " +
                "(company_name, job_role, location, application_date, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, company);
            pst.setString(2, role);
            pst.setString(3, location);
            pst.setDate(4, applicationDate);
            pst.setString(5, status);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Application added successfully!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

