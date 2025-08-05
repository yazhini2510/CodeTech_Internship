import java.io.*;
import java.util.Scanner;

public class FileHandler {

    static String filePath = "CodeTech.txt"; 

    public static void writeToFile(String content) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(content);
            System.out.println("✔ File written successfully.");
        } catch (IOException e) {
            System.out.println("✘ Error writing to file: " + e.getMessage());
        }
    }

    public static void readFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("📄 File contents:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("✘ Error reading file: " + e.getMessage());
        }
    }

    public static void appendToFile(String content) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write("\n" + content);
            System.out.println("✔ Content appended successfully.");
        } catch (IOException e) {
            System.out.println("✘ Error appending to file: " + e.getMessage());
        }
    }

    public static void replaceInFile(String oldText, String newText) {
        try {
            File file = new File(filePath);
            StringBuilder content = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line.replace(oldText, newText)).append("\n");
            }
            reader.close();

            FileWriter writer = new FileWriter(file);
            writer.write(content.toString());
            writer.close();
            System.out.println("✔ Text replaced successfully.");
        } catch (IOException e) {
            System.out.println("✘ Error replacing text: " + e.getMessage());
        }
    }

    public static void deleteFile() {
        File file = new File(filePath);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("🗑️ File deleted successfully.");
            } else {
                System.out.println("✘ Failed to delete the file.");
            }
        } else {
            System.out.println("❗ File does not exist.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("📂 File Handling Utility");
        System.out.println("1. Write to File");
        System.out.println("2. Read File");
        System.out.println("3. Append to File");
        System.out.println("4. Replace Text in File");
        System.out.println("5. Delete File");
        System.out.print("Choose option (1-5): ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch (choice) {
            case 1:
                System.out.print("Enter content to write: ");
                String contentToWrite = sc.nextLine();
                writeToFile(contentToWrite);
                break;
            case 2:
                readFromFile();
                break;
            case 3:
                System.out.print("Enter content to append: ");
                String contentToAppend = sc.nextLine();
                appendToFile(contentToAppend);
                break;
            case 4:
                System.out.print("Enter text to replace: ");
                String oldText = sc.nextLine();
                System.out.print("Enter new text: ");
                String newText = sc.nextLine();
                replaceInFile(oldText, newText);
                break;
            case 5:
                deleteFile();
                break;
            default:
                System.out.println("❌ Invalid option.");
        }

        sc.close();
    }
}
