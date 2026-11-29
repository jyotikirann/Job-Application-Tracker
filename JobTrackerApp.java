
import java.util.Scanner;

public class JobTrackerApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== JOB APPLICATION TRACKER =====");
            System.out.println("1. Add Application");
            System.out.println("2. View Applications");
            System.out.println("3. Search Applications");
            System.out.println("4. Update Application Status");
            System.out.println("5. Delete Application");
            System.out.println("6. Dashboard");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    AddApplication.main(new String[0]);
                    break;

                case 2:
                    ViewApplications.main(new String[0]);
                    break;

                case 3:
                    Main.main(new String[0]);
                    break;

                case 4:
                    UpdateApplication.main(new String[0]);
                    break;

                case 5:
                    DeleteApplication.main(new String[0]);
                    break;

                case 6:
                    Dashboard.main(new String[0]);
                    break;

                case 7:
                    System.out.println("Thank you for using Job Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}

