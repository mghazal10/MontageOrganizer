import java.util.Scanner;
import java.io.File;

public class MainUI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("   Montage Files Organizer (MVC Pattern) ");
        System.out.println("=========================================");
        System.out.println("Please enter the folder path:");
        System.out.print("Path: ");
        
        String folderPath = scanner.nextLine();
        File folder = new File(folderPath);
        
        if (folder.exists() && folder.isDirectory()) {
            System.out.println("\nSorting in progress... Please wait.");
            
            // استدعاء المتحكم
            FileManager manager = new FileManager(folderPath);
            manager.startSorting();
            
        } else {
            System.out.println("\nInvalid path or folder does not exist.");
        }
        
        scanner.close();
    }
}