package services;

import models.Report;
import java.io.*;
import java.util.*;

public class ReportManager {
    private ArrayList<Report> reports = new ArrayList<>();
    private final String filePath = "C:\\Users\\HP\\Documents\\My work\\WhisperBox\\reports.txt";

    public ReportManager() {
        loadReports();
    }

    public void submitReport(String content) {
        Report report = new Report(content);
        reports.add(report);
        saveReports();
    }

    public void viewReports() {
        if (reports.isEmpty()) {
            System.out.println("No reports yet!");
            return;
        }
        for (Report r : reports) {
            System.out.println(r);
        }
    }

    public void deleteReport(int id) {
        boolean removed = reports.removeIf(r -> r.getId() == id);
        if (removed) {
            saveReports();
            System.out.println("Report deleted!");
        } else {
            System.out.println("Report not found!");
        }
    }

    private void saveReports() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Report r : reports) {
                writer.write(r.getId() + ":" + r.getContent());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving reports: " + e.getMessage());
        }
    }

    private void loadReports() {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    reports.add(new Report(parts[1]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading reports: " + e.getMessage());
        }
    }
}
