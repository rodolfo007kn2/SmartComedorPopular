package com.comedores.storage;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static List<String> readAllLines(Path path){
        try{
            if(!Files.exists(path)) return new ArrayList<>();
            return Files.readAllLines(path);
        }catch(IOException e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void appendLine(Path path, String line){
        try{
            Files.createDirectories(path.getParent());
            try(PrintWriter out = new PrintWriter(new FileWriter(path.toFile(), true))){
                out.println(line);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static void writeAllLines(Path path, List<String> lines){
        try{
            Files.createDirectories(path.getParent());
            Files.write(path, lines);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
