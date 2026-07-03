# 💾 Data Backup System - Java File I/O Project

A console-based Data Backup System developed using Java File I/O, Serialization, CSV Processing, Compression, and File Management.

The project demonstrates binary data persistence, CSV import and export, GZIP compression, backup version management, automated cleanup, and data recovery.

---

## 📌 Project Overview

The Data Backup System is a Java console application designed to create, store, restore, and manage application backups.

The system allows users to create backups containing multiple data items and save the backup in binary, compressed, and CSV formats.

Users can restore backup data, import CSV files, view backup versions, remove old backup files, and analyze backup storage statistics.

The main objective of this project is to understand advanced Java File I/O and data persistence techniques.

---

## 🚀 Features

- Create application backups
- Store multiple data items
- Binary serialization
- Binary deserialization
- CSV data export
- CSV data import
- GZIP compression
- Compressed backup restoration
- Unique Backup ID generation
- Backup timestamps
- Backup descriptions
- Version management
- Backup history
- Old backup cleanup
- Backup storage statistics
- File counting
- Directory size calculation
- Automatic directory creation
- Console-based interactive menu
- Organized Java package structure

---

## 🧠 Java File I/O Concepts Used

### 1. Binary Serialization

Binary serialization is used to convert BackupData objects into binary files.

Binary backup files use the DAT file format.

Serialization allows complete backup objects to be stored on disk.

The backup object contains backup metadata and application data.

---

### 2. Binary Deserialization

Deserialization restores a BackupData object from a binary backup file.

The restored object contains the original backup information and stored data.

This allows the application to recover previously saved backup states.

---

### 3. CSV File Processing

The application supports CSV export and import.

CSV backup files contain:

- Data key
- Data value
- Data type

CSV files provide a human-readable backup format.

The application preserves supported data types during CSV import.

---

### 4. Buffered I/O

Buffered file operations are used for CSV processing.

Buffered reading improves sequential text file reading.

Buffered writing improves text file output operations.

Buffered I/O reduces unnecessary direct file operations.

---

### 5. Try-With-Resources

The project uses automatic resource management for file operations.

File streams, readers, and writers are automatically closed after operations complete.

This reduces resource leaks and improves file handling reliability.

---

### 6. GZIP Compression

GZIP compression is used to create compressed binary backup files.

Compressed backup files use the DAT.GZ format.

Compression can reduce backup storage requirements.

Compressed files can be restored directly by the application.

---

### 7. File and Directory Management

The application performs different file system operations.

These operations include:

- Directory creation
- File counting
- Directory size calculation
- File extension filtering
- File deletion
- Old backup cleanup

---

## 📂 Project Structure

DataBackupSystem  
│  
├── src  
│   └── com  
│       └── backup  
│           │  
│           ├── data  
│           │   └── BackupData.java  
│           │  
│           ├── io  
│           │   ├── BackupManager.java  
│           │   ├── CSVHandler.java  
│           │   └── FileUtils.java  
│           │  
│           ├── compression  
│           │   └── CompressionUtils.java  
│           │  
│           ├── version  
│           │   └── VersionManager.java  
│           │  
│           └── Main.java  
│  
├── backups  
├── versions  
├── docs  
│   ├── PROJECT_DOCUMENTATION.md  
│   └── screenshots  
│  
├── examples  
│   └── sample-backup.txt  
│  
├── README.md  
└── .gitignore

---

## 🏗️ System Architecture

The application follows a modular package-based architecture.

The system is divided into five major components:

1. Data Model
2. Backup Management
3. CSV Processing
4. Compression System
5. Version Management

The Main Application connects these components and provides a console-based user interface.

---

## 📦 Data Model

The BackupData component represents a complete application backup.

Each backup contains:

- Unique Backup ID
- Backup creation time
- Backup description
- Application data

Application data is stored as key-value information.

The system supports multiple data types.

---

## 💾 Backup Management

The Backup Manager controls the primary backup operations.

Its responsibilities include:

- Creating backups
- Saving binary files
- Creating compressed backups
- Exporting CSV files
- Restoring binary backups
- Restoring compressed backups
- Importing CSV data
- Cleaning old backup files
- Displaying backup statistics

When a backup is created, multiple backup formats are generated.

---

## 📄 CSV Processing

The CSV system manages text-based backup data.

Each CSV record contains:

- Key
- Value
- Type

Supported data types include:

- String
- Integer
- Double
- Boolean
- Long

The CSV handler converts text values back into supported Java data types during import.

---

## 🗜️ Compression System

The Compression System manages GZIP backup files.

Backup objects are serialized and compressed.

The compressed backup can later be decompressed and deserialized.

This combines object persistence with storage compression.

---

## 🕒 Version Management

The Version Manager stores backup versions.

Each backup receives a unique Backup ID.

A separate version file is created for every backup.

Users can display all available backup versions.

Versions are displayed with the latest backup first.

---

## 🆔 Backup Identification

Every backup receives a unique Backup ID.

The Backup ID helps distinguish different backup versions.

Backup creation time is also stored.

Backup files use timestamp-based names to prevent filename conflicts.

---

## 📁 Backup Formats

| Backup Format | Extension | Purpose |
|---------------|-----------|---------|
| Binary Backup | DAT | Object persistence |
| Compressed Backup | DAT.GZ | Compressed object storage |
| CSV Backup | CSV | Human-readable data |
| Version Backup | DAT | Backup version history |

---

## 🔄 Backup Creation Workflow

1. Start the application.
2. Select Create New Backup.
3. Enter the backup description.
4. Enter a data key.
5. Enter the data value.
6. Select the data type.
7. Add additional data items if required.
8. Create a BackupData object.
9. Generate a unique Backup ID.
10. Record the backup time.
11. Save the binary backup.
12. Create the compressed backup.
13. Export the backup to CSV.
14. Create a backup version.
15. Display the created backup files.

---

## ♻️ Backup Restoration

The system supports two backup restoration methods.

### Binary Restoration

Binary backup files can be deserialized.

The complete BackupData object is restored.

### Compressed Restoration

Compressed backup files are decompressed.

The backup object is then deserialized.

Both methods recover the original backup information and stored data.

---

## 📥 CSV Import

Users can import backup data from CSV files.

The application reads CSV records and restores key-value data.

The stored type information is used to convert values into supported data types.

Imported data is displayed in the console.

---

## 🧹 Backup Cleanup

The application can remove old backup files.

The user enters the number of days for which backups should be retained.

Files older than the selected retention period are identified.

Old files are deleted from the backup directory.

The system displays the number of removed files.

---

## 📊 Backup Statistics

The application provides backup storage statistics.

Statistics include:

- Number of binary backup files
- Number of compressed backup files
- Number of CSV files
- Total number of backup files
- Total backup storage usage

These statistics help analyze backup storage.

---

## 💻 Application Menu

The application provides the following menu options:

1. Create New Backup
2. Restore from Binary
3. Restore from Compressed
4. Import from CSV
5. List All Versions
6. Cleanup Old Backups
7. Backup Statistics
8. Exit

---

## 📊 Sample Backup Data

Backup Description: User Database Backup

Data Items:

- users_count: 1500
- last_backup: 2026-06-27
- database_size_mb: 2450.75
- active: true

Supported data types allow backup information to contain different kinds of values.

---

## 🧪 Testing

| Test Case | Input | Expected Result |
|-----------|-------|-----------------|
| Create Backup | Valid backup data | Backup created successfully |
| Multiple Items | Four data items | All items stored |
| Binary Restore | Valid DAT file | Backup restored |
| Compressed Restore | Valid DAT.GZ file | Backup restored |
| CSV Import | Valid CSV file | CSV data displayed |
| List Versions | Existing backups | Versions displayed |
| Empty Versions | No versions | No versions message |
| Cleanup | Retention days | Old files removed |
| Statistics | Existing backups | File statistics displayed |
| Invalid File | Invalid path | Operation failed message |
| Exit | Menu Choice 8 | Application closes |

---

## ⚡ File Handling Benefits

The system demonstrates different storage strategies.

Binary serialization preserves complete Java objects.

CSV provides readable and portable data.

GZIP compression reduces backup storage requirements.

Version management maintains backup history.

Automated cleanup helps manage storage usage.

---

## ⚙️ Technologies Used

- Java
- Java File I/O
- Java Serialization
- CSV Processing
- GZIP Compression
- Java Collections
- IntelliJ IDEA
- Git
- GitHub

---

## 🛠️ Setup Instructions

### Prerequisites

The following software is required:

- Java JDK 17 or above
- IntelliJ IDEA
- Git

### Project Setup

1. Download or clone the project repository.
2. Open IntelliJ IDEA.
3. Select Open.
4. Select the DataBackupSystem project folder.
5. Configure Java JDK 17 or above.
6. Open Main.java.
7. Run the Main class.
8. Use the IntelliJ console to interact with the application.

---

## ▶️ How to Run

Open the project in IntelliJ IDEA.

Navigate to:

src → com → backup → Main.java

Run the Main class.

The Data Backup System menu will appear in the console.

Select a menu option and follow the displayed instructions.

---

## 🎯 Learning Outcomes

This project helped in understanding:

- File I/O
- Binary serialization
- Binary deserialization
- Serializable interface
- Object input streams
- Object output streams
- Buffered reading
- Buffered writing
- CSV processing
- Data type conversion
- GZIP compression
- File management
- Directory management
- File filtering
- File deletion
- Backup versioning
- Backup recovery
- Resource management
- Try-with-resources
- Modular Java application design

---

## 🔮 Future Improvements

The following features can be added:

- Scheduled automatic backups
- Incremental backups
- Differential backups
- Backup encryption
- Password-protected backups
- Cloud backup storage
- Database backup support
- ZIP archive support
- Backup integrity validation
- Checksum verification
- Restore point selection
- Backup configuration files
- Spring Boot REST API
- Web-based backup dashboard
- User authentication

---

## 👨‍💻 Author

**Om Mishra**

B.Tech Computer Science and Engineering  
Specialization: Artificial Intelligence & Machine Learning

---

## 📄 License

This project is developed for educational and learning purposes.