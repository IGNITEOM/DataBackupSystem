package com.backup.compression;

import com.backup.data.BackupData;

import java.io.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class CompressionUtils {

    public static void saveCompressed(
            BackupData backup,
            String filePath) throws IOException {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new GZIPOutputStream(
                                     new FileOutputStream(
                                             filePath
                                     )
                             )
                     )) {

            output.writeObject(backup);
        }
    }

    public static BackupData restoreCompressed(
            String filePath)
            throws IOException,
            ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new GZIPInputStream(
                                     new FileInputStream(
                                             filePath
                                     )
                             )
                     )) {

            return (BackupData) input.readObject();
        }
    }
}