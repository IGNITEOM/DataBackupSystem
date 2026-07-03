package com.backup.io;

import com.backup.data.BackupData;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class CSVHandler {

    public static void exportToCSV(
            BackupData backup,
            String filePath) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(filePath))) {

            writer.write("Key,Value,Type");
            writer.newLine();

            for (Map.Entry<String, Object> entry
                    : backup.getData().entrySet()) {

                Object value = entry.getValue();

                writer.write(
                        escape(entry.getKey())
                                + ","
                                + escape(String.valueOf(value))
                                + ","
                                + escape(
                                value.getClass()
                                        .getSimpleName()
                        )
                );

                writer.newLine();
            }
        }
    }

    public static Map<String, Object> importFromCSV(
            String filePath) throws IOException {

        Map<String, Object> data =
                new HashMap<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(filePath))) {

            String line;

            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = parseCSVLine(line);

                if (parts.length >= 3) {

                    data.put(
                            parts[0],
                            convertValue(
                                    parts[1],
                                    parts[2]
                            )
                    );
                }
            }
        }

        return data;
    }

    private static String escape(String value) {

        return "\""
                + value.replace("\"", "\"\"")
                + "\"";
    }

    private static String[] parseCSVLine(
            String line) {

        StringBuilder current =
                new StringBuilder();

        java.util.List<String> values =
                new java.util.ArrayList<>();

        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char character = line.charAt(i);

            if (character == '"') {

                if (inQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    current.append('"');
                    i++;

                } else {

                    inQuotes = !inQuotes;
                }

            } else if (character == ','
                    && !inQuotes) {

                values.add(current.toString());

                current = new StringBuilder();

            } else {

                current.append(character);
            }
        }

        values.add(current.toString());

        return values.toArray(new String[0]);
    }

    private static Object convertValue(
            String value,
            String type) {

        try {

            return switch (type) {

                case "Integer" ->
                        Integer.parseInt(value);

                case "Double" ->
                        Double.parseDouble(value);

                case "Boolean" ->
                        Boolean.parseBoolean(value);

                case "Long" ->
                        Long.parseLong(value);

                default -> value;
            };

        } catch (Exception exception) {

            return value;
        }
    }
}