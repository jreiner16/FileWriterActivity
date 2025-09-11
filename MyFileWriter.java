
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class MyFileWriter {
    public static void main(String[] args) {
        GenerateFileInHiddenFolder("random text");

        // String data = "Hello, World!";
        // String fileName1 = "example.txt";
        // String fileName2 = "example2.txt";
        // String fileName3 = "example3.txt";
        // String fileName4 = "example4.txt";
        // String fileName5 = "example5.txt";

        // // 1. Using FileWriter
        // try (FileWriter writer = new FileWriter(fileName1)) {
        // writer.write(data);
        // } catch (IOException e) {
        // e.printStackTrace();
        // }

        // // 2. Using BufferedWriter
        // try (BufferedWriter bufferedWriter = new BufferedWriter(new
        // FileWriter(fileName2))) {
        // bufferedWriter.write(data);
        // } catch (IOException e) {
        // e.printStackTrace();
        // }

        // // 3. Using FileOutputStream
        // try (FileOutputStream outputStream = new FileOutputStream(fileName3)) {
        // outputStream.write(data.getBytes());
        // } catch (IOException e) {
        // e.printStackTrace();
        // }

        // // 4. Using BufferedOutputStream
        // try (BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new
        // FileOutputStream(fileName4))) {
        // bufferedOutputStream.write(data.getBytes());
        // } catch (IOException e) {
        // e.printStackTrace();
        // }

        // // 5. Using Files (java.nio.file)
        // try {
        // Files.write(Paths.get(fileName5), data.getBytes(StandardCharsets.UTF_8));
        // } catch (IOException e) {
        // e.printStackTrace();
        // }
    }

    public static void GenerateHiddenFile(String text) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(".secretFileWithUniqueName.txt"))) {
            bufferedWriter.write(text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void GenerateFileInHiddenFolder(String text) {
        new File(".hiddenFolderWithUniqueName").mkdir();
        try (BufferedWriter bufferedWriter = new BufferedWriter(
                new FileWriter(
                        ".hiddenFolderWithUniqueName/publicFileWithUniqueName.txt"))) {
            bufferedWriter.write(text);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // JOE REINER HELLO THIS IS NATHAN

    public static void CreateDir(String name){
        if(new File(name).exists()){
            return;
        }
        else{
            File dir = new File("Nathan's Directory");
            dir.mkdir();
        }
    }
}