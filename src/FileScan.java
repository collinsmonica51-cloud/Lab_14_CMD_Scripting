import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class FileScan {

    public static void main(String[] args) {
        File fileToScan = null;

        // Step 4: Check for command line argument
        if (args.length == 1) {
            fileToScan = new File(args[0]);

            if (!fileToScan.exists()) {
                System.out.println("ERROR: File not found -> " + args[0]);
                System.out.println("Launching JFileChooser instead...");
                fileToScan = chooseFile();
            }
        } else {
            // No argument → Open JFileChooser
            fileToScan = chooseFile();
        }

        if (fileToScan == null) {
            System.out.println("No file selected. Exiting...");
            return;
        }

        System.out.println("Scanning File: " + fileToScan.getName());
        scanFile(fileToScan);
    }

    /**
     * Opens a JFileChooser and returns the selected file.
     */
    private static File chooseFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        }
        return null;
    }

    /**
     * Scans the file and prints line count, word count, and character count.
     */
    private static void scanFile(File file) {
        int lines = 0;
        int words = 0;
        int chars = 0;

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lines++;
                chars += line.length();
                words += line.split("\\s+").length;
            }

            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);

        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Unable to read file!");
        }
    }
}
