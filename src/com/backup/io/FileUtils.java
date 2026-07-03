package com.backup.io;

import java.io.File;

public class FileUtils {

    public static void createDirectory(
            String directoryPath) {

        File directory =
                new File(directoryPath);

        if (!directory.exists()) {

            directory.mkdirs();
        }
    }

    public static long getDirectorySize(
            File directory) {

        long size = 0;

        File[] files = directory.listFiles();

        if (files == null) {
            return 0;
        }

        for (File file : files) {

            if (file.isDirectory()) {

                size += getDirectorySize(file);

            } else {

                size += file.length();
            }
        }

        return size;
    }

    public static int countFilesByExtension(
            File directory,
            String extension) {

        File[] files = directory.listFiles(
                (dir, name) ->
                        name.endsWith(extension)
        );

        return files == null ? 0 : files.length;
    }

    public static String formatFileSize(long bytes) {

        if (bytes < 1024) {
            return bytes + " B";
        }

        double kb = bytes / 1024.0;

        if (kb < 1024) {

            return String.format(
                    "%.2f KB",
                    kb
            );
        }

        return String.format(
                "%.2f MB",
                kb / 1024.0
        );
    }
}