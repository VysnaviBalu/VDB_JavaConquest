package org.example.readWriteFiles.local;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Scanner;

public class FileReadingWriting {

    public static void readFile(File file){
        try {
            Scanner reader = new Scanner(file);
            while(reader.hasNextLine()){
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException ex){
            throw new RuntimeException(ex);
        }
    }

    public static void appendFile(File file, String textAppend) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writer.newLine();
            writer.write(textAppend);
        } catch(IOException e){
            throw new RuntimeException(e.getMessage());
        }
    }


    public static void main(String[] args){
        File file = new File("Example.txt");
        String textAppend = "This is old format";
        readFile(file);
        appendFile(file, textAppend);
    }
}
