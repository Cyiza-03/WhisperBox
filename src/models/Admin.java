package models;

import services.ReportManager;
import java.util.Scanner;

public class Admin extends User {
    
    private ReportManager reportManager;
    private static final String password = "admin123";
    private Scanner input;

    public Admin(String username, ReportManager reportManager, Scanner input) {
        super(username);
        this.reportManager = reportManager;
        this.input = input;
    }

    public void showMenu() {
        
        
        System.out.println("\nEnter admin password: ");
        String pass = input.nextLine();

        if(!pass.equals(password)){
            System.out.println("Incorrect password!");
            return;
        
        }

        int choice;

        do{
            System.out.println("\n____Admin pannel____");
            System.out.println("1. View all reports");
            System.out.println("2. Delete a report");
            System.out.println("3. Exit");
            System.out.println("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    reportManager.viewReports();
                    break;
                case 2:
                    System.out.println("Enter report number to delete: ");
                    int num = input.nextInt();
                    reportManager.deleteReport(num);
                    break;
                case 3:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
            
        }while (choice !=3);

        
    }
}
