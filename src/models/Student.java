package models;

import services.ReportManager;
import java.util.Scanner;

public class Student extends User {

    private ReportManager reportManager;
    private Scanner input;

    public Student(String username, ReportManager reportManager, Scanner input) {
        super(username);
        this.reportManager = reportManager;
        this.input = input ;
    }

    @Override
    public void showMenu() {
        
        System.out.println("\n___Student Whisper Box___");
        System.out.print("Enter your report anonymously: ");
        String content = input.nextLine();

        reportManager.submitReport(content);
        System.out.println("Your report has been submitted anonymously!\n");

    }
}
