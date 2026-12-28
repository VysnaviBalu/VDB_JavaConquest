package org.example.readWriteFiles.local;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.file.StandardOpenOption;

public class FilePathReadingWriting{

    public static void readFile(Path filePath) throws IOException {
        String content = Files.readString(filePath);
        System.out.println(content);
    }

    public static void appendFile(Path filePath, String textToAppend) throws IOException {
        String content = System.lineSeparator() + textToAppend;
        Files.writeString(
                filePath, content, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }
    public static void main (String[] args)  throws IOException {
        Path filePath = Path.of("Example.txt");
        readFile(filePath);
        String textAppend ="hehehee lets keep learning";
        appendFile(filePath,textAppend);
    }

}
