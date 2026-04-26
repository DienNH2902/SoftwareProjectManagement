package tools;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    
    //Read all file lines
    public static List<String> readLinesFromFile(String filename) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Cannot read file: " + filename);
        }
        return lines;
    }
    
    //Save all lines to file
    public static boolean writeLinesToFile(String filename, List<String> lines) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (String line : lines) {
                pw.println(line);
            }
            return true;
        } catch (IOException e) {
            System.out.println("Cannot write to file: " + filename);
            return false;
        }
    }
    
    //Check if file existed
//    public static boolean fileExists(String filename) {
//        File file = new File(filename);
//        return file.exists() && file.isFile();
//    }
    
    //Create new file if not existed
//    public static boolean createFileIfNotExists(String filename) {
//        File file = new File(filename);
//        if (!file.exists()) {
//            try {
//                return file.createNewFile();
//            } catch (IOException e) {
//                System.out.println("Cannot create file: " + filename);
//                return false;
//            }
//        }
//        return true;
//    }
}
