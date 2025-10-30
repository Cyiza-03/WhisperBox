import models.*;
import services.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ReportManager reportManager = new ReportManager();
        Scanner input = new Scanner(System.in);

        while(true) { 
            System.out.println("\n___Whisper Box___");
            System.out.println("1. Submit Report (student)");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    Student student = new Student("Anonymous", reportManager, input);
                    student.showMenu();
                    break;
                case 2:
                    Admin admin = new Admin("Admin", reportManager, input);
                    admin.showMenu();
                    break;
                case 3:
                    System.out.println("Exiting...Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }

            
        }

        
    }

    
}
