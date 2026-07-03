package com.backup.data;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackupData implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String backupId;
    private final Date backupTime;
    private final Map<String, Object> data;
    private final String description;

    public BackupData(String description,
                      Map<String, Object> data) {

        this.backupId = UUID.randomUUID().toString();
        this.backupTime = new Date();
        this.description = description;
        this.data = new HashMap<>(data);
    }

    public String getBackupId() {
        return backupId;
    }

    public Date getBackupTime() {
        return backupTime;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, Object> getData() {
        return new HashMap<>(data);
    }

    @Override
    public String toString() {

        SimpleDateFormat format =
                new SimpleDateFormat(
                        "yyyy-MM-dd HH:mm:ss"
                );

        return String.format(
                "Backup ID: %s%nTime: %s%nDescription: %s%nData Items: %d",
                backupId,
                format.format(backupTime),
                description,
                data.size()
        );
    }
}