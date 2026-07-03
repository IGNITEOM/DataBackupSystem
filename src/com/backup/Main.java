package com.backup;

import com.backup.data.BackupData;
import com.backup.io.BackupManager;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        BackupManager backupManager =
                new BackupManager();

        int choice;

        do {

            System.out.println(
                    "\n=== DATA BACKUP SYSTEM ==="
            );

            System.out.println(
                    "1. Create New Backup"
            );

            System.out.println(
                    "2. Restore from Binary"
            );

            System.out.println(
                    "3. Restore from Compressed"
            );

            System.out.println(
                    "4. Import from CSV"
            );

            System.out.println(
                    "5. List All Versions"
            );

            System.out.println(
                    "6. Cleanup Old Backups"
            );

            System.out.println(
                    "7. Backup Statistics"
            );

            System.out.println(
                    "8. Exit"
            );

            System.out.print(
                    "Enter your choice: "
            );

            choice = scanner.nextInt();

            scanner.nextLine();

            try {

                switch (choice) {

                    case 1 ->
                            createBackup(
                                    scanner,
                                    backupManager
                            );

                    case 2 ->
                            restoreBinary(
                                    scanner,
                                    backupManager
                            );

                    case 3 ->
                            restoreCompressed(
                                    scanner,
                                    backupManager
                            );

                    case 4 ->
                            importCSV(
                                    scanner,
                                    backupManager
                            );

                    case 5 ->
                            listVersions(
                                    backupManager
                            );

                    case 6 ->
                            cleanupBackups(
                                    scanner,
                                    backupManager
                            );

                    case 7 ->
                            backupManager
                                    .displayStatistics();

                    case 8 ->
                            System.out.println(
                                    "Thank you for using Data Backup System!"
                            );

                    default ->
                            System.out.println(
                                    "Invalid choice!"
                            );
                }

            } catch (Exception exception) {

                System.out.println(
                        "Operation failed: "
                                + exception.getMessage()
                );
            }

        } while (choice != 8);

        scanner.close();
    }

    private static void createBackup(
            Scanner scanner,
            BackupManager backupManager)
            throws Exception {

        System.out.println(
                "\n=== CREATE NEW BACKUP ==="
        );

        System.out.print(
                "Enter backup description: "
        );

        String description =
                scanner.nextLine();

        Map<String, Object> data =
                new HashMap<>();

        boolean addMore = true;

        while (addMore) {

            System.out.print("Enter key: ");

            String key =
                    scanner.nextLine();

            System.out.print("Enter value: ");

            String value =
                    scanner.nextLine();

            System.out.print(
                    "Enter type (String/Integer/Double/Boolean): "
            );

            String type =
                    scanner.nextLine();

            data.put(
                    key,
                    convertValue(value, type)
            );

            System.out.print(
                    "Add more items? (y/n): "
            );

            addMore =
                    scanner.nextLine()
                            .equalsIgnoreCase("y");
        }

        String backupId =
                backupManager.createBackup(
                        description,
                        data
                );

        System.out.println(
                "\nBackup ID: "
                        + backupId
        );
    }

    private static void restoreBinary(
            Scanner scanner,
            BackupManager backupManager)
            throws Exception {

        System.out.print(
                "Enter binary file path: "
        );

        String filePath =
                scanner.nextLine();

        BackupData backup =
                backupManager
                        .restoreFromBinary(
                                filePath
                        );

        displayBackup(backup);
    }

    private static void restoreCompressed(
            Scanner scanner,
            BackupManager backupManager)
            throws Exception {

        System.out.print(
                "Enter compressed file path: "
        );

        String filePath =
                scanner.nextLine();

        BackupData backup =
                backupManager
                        .restoreFromCompressed(
                                filePath
                        );

        displayBackup(backup);
    }

    private static void importCSV(
            Scanner scanner,
            BackupManager backupManager)
            throws Exception {

        System.out.print(
                "Enter CSV file path: "
        );

        String filePath =
                scanner.nextLine();

        Map<String, Object> data =
                backupManager
                        .importFromCSV(filePath);

        System.out.println(
                "\n=== IMPORTED CSV DATA ==="
        );

        displayData(data);
    }

    private static void listVersions(
            BackupManager backupManager)
            throws Exception {

        List<BackupData> versions =
                backupManager
                        .getVersionManager()
                        .listAllVersions();

        System.out.println(
                "\n=== ALL BACKUP VERSIONS ==="
        );

        if (versions.isEmpty()) {

            System.out.println(
                    "No backup versions found!"
            );

            return;
        }

        int versionNumber = 1;

        for (BackupData backup : versions) {

            System.out.println(
                    "\nVersion "
                            + versionNumber++
                            + ":"
            );

            System.out.println(backup);
        }

        System.out.println(
                "\nTotal Versions: "
                        + versions.size()
        );
    }

    private static void cleanupBackups(
            Scanner scanner,
            BackupManager backupManager) {

        System.out.print(
                "Enter days to keep backups: "
        );

        int days =
                scanner.nextInt();

        scanner.nextLine();

        int deleted =
                backupManager
                        .cleanupOldBackups(days);

        System.out.println(
                "Cleanup completed! "
                        + deleted
                        + " files removed."
        );
    }

    private static void displayBackup(
            BackupData backup) {

        System.out.println(
                "\n=== RESTORED BACKUP ==="
        );

        System.out.println(backup);

        System.out.println(
                "\nData Contents:"
        );

        displayData(
                backup.getData()
        );
    }

    private static void displayData(
            Map<String, Object> data) {

        int count = 1;

        for (Map.Entry<String, Object> entry
                : data.entrySet()) {

            Object value = entry.getValue();

            System.out.println(
                    count++
                            + ". "
                            + entry.getKey()
                            + " = "
                            + value
                            + " ("
                            + value.getClass()
                            .getSimpleName()
                            + ")"
            );
        }
    }

    private static Object convertValue(
            String value,
            String type) {

        try {

            return switch (
                    type.toLowerCase()) {

                case "integer" ->
                        Integer.parseInt(value);

                case "double" ->
                        Double.parseDouble(value);

                case "boolean" ->
                        Boolean.parseBoolean(value);

                default -> value;
            };

        } catch (Exception exception) {

            return value;
        }
    }
}