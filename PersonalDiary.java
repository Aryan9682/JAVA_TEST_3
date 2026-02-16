package com.test3;
import java.io.*;

public class PersonalDiary{
    public void writeNote(String fileName, String note) {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("Diary file created: " + fileName);
            }
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(note);
            bw.newLine();

            bw.close();
            System.out.println("Note added successfully.");

        } catch (IOException e) {
            System.out.println("Error: Could not save note.");
        }
    }

    public void createBackup(String sourceFile, String backupFile) {
        try (
                BufferedReader br = new BufferedReader(new FileReader(sourceFile));
                BufferedWriter bw = new BufferedWriter(new FileWriter(backupFile))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Backup created successfully: " + backupFile);

        } catch (IOException e) {
            System.out.println("Error: Could not create backup.");
        }
    }
}

