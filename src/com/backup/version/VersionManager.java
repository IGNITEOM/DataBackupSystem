package com.backup.version;

import com.backup.data.BackupData;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VersionManager {

    private static final String VERSION_DIR =
            "versions";

    public VersionManager() {

        new File(VERSION_DIR).mkdirs();
    }

    public void createVersion(
            BackupData backup) throws IOException {

        String filePath =
                VERSION_DIR
                        + File.separator
                        + "version_"
                        + backup.getBackupId()
                        + ".dat";

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(
                                     filePath
                             )
                     )) {

            output.writeObject(backup);
        }
    }

    public List<BackupData> listAllVersions()
            throws IOException,
            ClassNotFoundException {

        List<BackupData> versions =
                new ArrayList<>();

        File directory =
                new File(VERSION_DIR);

        File[] files = directory.listFiles(
                (dir, name) ->
                        name.endsWith(".dat")
        );

        if (files != null) {

            for (File file : files) {

                try (ObjectInputStream input =
                             new ObjectInputStream(
                                     new FileInputStream(
                                             file
                                     )
                             )) {

                    versions.add(
                            (BackupData)
                                    input.readObject()
                    );
                }
            }
        }

        versions.sort(
                (backup1, backup2) ->
                        backup2.getBackupTime()
                                .compareTo(
                                        backup1.getBackupTime()
                                )
        );

        return versions;
    }
}