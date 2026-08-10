package com.xiaoyang.roadmap.week0405.labs;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;



public class FilesLab {
    public static void main(String[] args) throws IOException {
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path dataPath = projectPath.resolve(Path.of("data"));
        Files.createDirectories(dataPath);
        dataPath = dataPath.resolve("files-lab.txt");
        Files.writeString(dataPath,"13800000001,测试用户A"+ System.lineSeparator() ,StandardCharsets.UTF_8, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);//强制清除
        Files.writeString(dataPath,"13900000002,测试用户B"+ System.lineSeparator() ,StandardCharsets.UTF_8, StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        System.out.println(Files.exists(dataPath));
        String ss = Files.readString(dataPath,StandardCharsets.UTF_8);
        System.out.println(ss);
        if (Files.size(dataPath)>0){
            System.out.println("size > 0:true");
        }else {
            System.out.println("size > 0:false");
        }
    }
}
