package com.xiaoyang.roadmap.week0405.labs;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class BufferedIoLab {
    public static void main(String[] args) throws IOException {
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path dataPath = projectPath.resolve("data");
        Path filePath = dataPath.resolve("buffered-lab.txt");

        Files.createDirectories(dataPath);
        try(BufferedWriter writer =
                    Files.newBufferedWriter(filePath, StandardCharsets.UTF_8, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING,StandardOpenOption.WRITE)) {


            writer.write("13800000001,测试用户A");
            writer.newLine();

            writer.newLine();

            writer.write("13900000002,测试用户B");
            writer.newLine();
        }

        try(BufferedReader reader = Files.newBufferedReader(filePath,StandardCharsets.UTF_8)){
            String line;
            int lineCount = 0,emptyCount=0;
            while ((line = reader.readLine())!=null){
                if (line.isEmpty()){
                    System.out.println("line "+ ++lineCount +"：<EMPTY>");
                    emptyCount++;
                    continue;
                }
                System.out.println("line "+ ++lineCount +"："+line);
            }
            System.out.println("total lines: "+lineCount);
            System.out.println("empty lines: "+emptyCount);
        }
    }
}
