/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.prog6_assignment;

/**
 *
 * @author RC_Student_lab
 */


import java.util.Scanner;

public class SeriesAppMain {
    private static final Scanner scanner = new Scanner(System.in);
    private static final SeriesManager manager = new SeriesManager();

    public static void main(String[] args) {
        runApplication();
    }

    public static void runApplication() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> captureSeriesFlow();
                case "2" -> searchSeriesFlow();
                case "3" -> updateSeriesFlow();
                case "4" -> deleteSeriesFlow();
                case "5" -> viewReportFlow();
                case "6" -> { exit = true; System.out.println("Exiting application. Bye!"); }
                default -> System.out.println("Invalid choice. Enter a number 1-6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== TV Series Management ===");
        System.out.println("1. Capture new TV series");
        System.out.println("2. Search for a TV series");
        System.out.println("3. Update existing TV series");
        System.out.println("4. Delete TV series");
        System.out.println("5. View series report");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    private static void captureSeriesFlow() {
        System.out.println("-- Capture New Series --");
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine().trim();

        String ageStr;
        while (true) {
            System.out.print("Enter Age Restriction (2-18): ");
            ageStr = scanner.nextLine().trim();
            if (SeriesManager.isValidAge(ageStr)) break;
            System.out.println("Invalid age. Must be a number between 2 and 18.");
        }
        int age = Integer.parseInt(ageStr);

        int episodes = -1;
        while (episodes < 0) {
            System.out.print("Enter Number Of Episodes (positive integer): ");
            String epStr = scanner.nextLine().trim();
            try {
                episodes = Integer.parseInt(epStr);
                if (episodes < 0) System.out.println("Number of episodes must be 0 or greater.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer for episodes.");
            }
        }

        SeriesModel model = new SeriesModel(id, name, age, episodes);
        boolean added = manager.captureSeries(model);
        if (added) System.out.println("Series details have been successfully saved.");
        else System.out.println("Series ID already exists. Capture failed.");
    }

    private static void searchSeriesFlow() {
        System.out.println("-- Search Series --");
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine().trim();
        SeriesModel s = manager.searchSeries(id);
        if (s != null) System.out.println("Series found: " + s.toString());
        else System.out.println("No series data could be found for ID: " + id);
    }

    private static void updateSeriesFlow() {
        System.out.println("-- Update Series --");
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine().trim();
        SeriesModel s = manager.searchSeries(id);
        if (s == null) { System.out.println("Series not found."); return; }
        System.out.println("Current: " + s.toString());

        System.out.print("Enter new name (leave blank to keep): ");
        String newName = scanner.nextLine().trim();

        Integer newAge = null;
        System.out.print("Enter new Age Restriction (leave blank to keep): ");
        String ageStr = scanner.nextLine().trim();
        if (!ageStr.isBlank()) {
            while (!SeriesManager.isValidAge(ageStr)) {
                System.out.println("Invalid age. Must be a number between 2 and 18.");
                System.out.print("Enter new Age Restriction (leave blank to keep): ");
                ageStr = scanner.nextLine().trim();
                if (ageStr.isBlank()) break;
            }
            if (!ageStr.isBlank()) newAge = Integer.parseInt(ageStr);
        }

        Integer newEpisodes = null;
        System.out.print("Enter new Number Of Episodes (leave blank to keep): ");
        String epStr = scanner.nextLine().trim();
        if (!epStr.isBlank()) {
            try { newEpisodes = Integer.parseInt(epStr); }
            catch (NumberFormatException e) { System.out.println("Invalid episodes input. Keeping old value."); }
        }

        boolean updated = manager.updateSeries(id, newName.isBlank() ? null : newName, newAge, newEpisodes);
        if (updated) System.out.println("Series successfully updated.");
        else System.out.println("Update failed.");
    }

    private static void deleteSeriesFlow() {
        System.out.println("-- Delete Series --");
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine().trim();
        SeriesModel s = manager.searchSeries(id);
        if (s == null) { System.out.println("Series not found."); return; }
        System.out.println("Found: " + s.toString());
        System.out.print("Are you sure you want to delete this series? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            boolean deleted = manager.deleteSeries(id);
            if (deleted) System.out.println("Series successfully deleted.");
            else System.out.println("Delete failed.");
        } else System.out.println("Delete cancelled.");
    }

    private static void viewReportFlow() {
        System.out.println(manager.seriesReport());
    }
}
