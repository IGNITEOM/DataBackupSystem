package com.backup.io;

import com.backup.compression.CompressionUtils;
import com.backup.data.BackupData;
import com.backup.version.VersionManager;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class BackupManager {

    private static final String BACKUP_DIR =
            "backups";

    private final VersionManager versionManager;

    public BackupManager() {

        FileUtils.createDirectory(BACKUP_DIR);

        versionManager =
                new VersionManager();
    }

    public String createBackup(
            String description,
            Map<String, Object> data)
            throws IOException {

        BackupData backup =
                new BackupData(
                        description,
                        data
                );

        String timestamp =
                new SimpleDateFormat(
                        "yyyyMMdd_HHmmss_SSS"
                ).format(new Date());

        String baseName =
                BACKUP_DIR
                        + File.separator
                        + "backup_"
                        + timestamp;

        saveToBinary(
                backup,
                baseName + ".dat"
        );

        CompressionUtils.saveCompressed(
                backup,
                baseName + ".dat.gz"
        );

        CSVHandler.exportToCSV(
                backup,
                baseName + ".csv"
        );

        versionManager.createVersion(backup);

        System.out.println(
                "\nBackup created successfully!"
        );

        System.out.println("Files created:");

        System.out.println(
                baseName + ".dat"
        );

        System.out.println(
                baseName + ".dat.gz"
        );

        System.out.println(
                baseName + ".csv"
        );

        return backup.getBackupId();
    }

    private void saveToBinary(
            BackupData backup,
            String filePath)
            throws IOException {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(
                                     filePath
                             )
                     )) {

            output.writeObject(backup);
        }
    }

    public BackupData restoreFromBinary(
            String filePath)
            throws IOException,
            ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(
                                     filePath
                             )
                     )) {

            return (BackupData) input.readObject();
        }
    }

    public BackupData restoreFromCompressed(
            String filePath)
            throws IOException,
            ClassNotFoundException {

        return CompressionUtils
                .restoreCompressed(filePath);
    }

    public Map<String, Object> importFromCSV(
            String filePath)
            throws IOException {

        return CSVHandler
                .importFromCSV(filePath);
    }

    public VersionManager getVersionManager() {

        return versionManager;
    }

    public int cleanupOldBackups(int keepDays) {

        File directory =
                new File(BACKUP_DIR);

        File[] files = directory.listFiles();

        if (files == null) {
            return 0;
        }

        long cutoffTime =
                System.currentTimeMillis()
                        - keepDays
                        * 24L
                        * 60
                        * 60
                        * 1000;

        int deletedFiles = 0;

        for (File file : files) {

            if (file.lastModified()
                    < cutoffTime) {

                if (file.delete()) {

                    System.out.println(
                            "Deleted old backup: "
                                    + file.getName()
                    );

                    deletedFiles++;
                }
            }
        }

        return deletedFiles;
    }

    public void displayStatistics() {

        File backupDirectory =
                new File(BACKUP_DIR);

        int binaryFiles =
                FileUtils.countFilesByExtension(
                        backupDirectory,
                        ".dat"
                );

        int compressedFiles =
                FileUtils.countFilesByExtension(
                        backupDirectory,
                        ".dat.gz"
                );

        int csvFiles =
                FileUtils.countFilesByExtension(
                        backupDirectory,
                        ".csv"
                );

        long totalSize =
                FileUtils.getDirectorySize(
                        backupDirectory
                );

        System.out.println(
                "\n=== BACKUP STATISTICS ==="
        );

        System.out.println(
                "Binary Files: "
                        + binaryFiles
        );

        System.out.println(
                "Compressed Files: "
                        + compressedFiles
        );

        System.out.println(
                "CSV Files: "
                        + csvFiles
        );

        System.out.println(
                "Total Backup Files: "
                        + (
                        binaryFiles
                                + compressedFiles
                                + csvFiles
                )
        );

        System.out.println(
                "Total Storage Usage: "
                        + FileUtils
                        .formatFileSize(totalSize)
        );
    }
}