package lt.vcd;
import java.io.File;
import java.util.Scanner;

public class Main {

    public static long getDirectorySize(File folder) {
        long totalSize = 0;
        File[] files = folder.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    totalSize += file.length();
                } else if (file.isDirectory()) {
                    totalSize += getDirectorySize(file);
                }
            }
        }
        return totalSize;
    }

    public static void printSubdirectoriesSizes(File folder) {
        long size = getDirectorySize(folder);
        double kb = size / 1024.0;
        double mb = size / (1024.0 * 1024.0);

        System.out.printf("%s -> %.2f MB | %.2f KB | %d bytes%n",
                folder.getPath(), mb, kb, size);

        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    printSubdirectoriesSizes(file);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter directory name: ");
        String dirName = scanner.nextLine();

        File directory = new File(dirName);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Error: Directory does not exist.");
        } else {
            long totalBytes = getDirectorySize(directory);
            double totalKB = totalBytes / 1024.0;
            double totalMB = totalBytes / (1024.0 * 1024.0);

            System.out.println("\nTotal size of directory:");
            System.out.printf("%.2f MB | %.2f KB | %d bytes%n", totalMB, totalKB, totalBytes);

            System.out.println("\nSize of each directory and subdirectory:");
            printSubdirectoriesSizes(directory);
        }

        scanner.close();
    }
}
