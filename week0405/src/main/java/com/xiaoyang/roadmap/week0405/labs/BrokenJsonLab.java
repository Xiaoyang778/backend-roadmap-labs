package com.xiaoyang.roadmap.week0405.labs;

import com.xiaoyang.roadmap.week0405.entity.ContactEntity;
import com.xiaoyang.roadmap.week0405.storage.ContactDataException;
import com.xiaoyang.roadmap.week0405.storage.ContactJsonStore;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class BrokenJsonLab {
    public static void main(String[] args) throws IOException {
        boolean detected = false;
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path dataPath = projectPath.resolve("data");
        Files.createDirectories(dataPath);
        Path filePath = dataPath.resolve("broken-contacts-lab.json");
        String brokenJson = "[ {\n" +
                "\"name\" : \"测试用例1\",\n" +
                "\"phone\" : \"11111111111\"\n"+
                "} ";
        Files.writeString(filePath,brokenJson, StandardCharsets.UTF_8);
        ContactJsonStore contactJsonStore = new ContactJsonStore();

        try {
            contactJsonStore.load(filePath);
        } catch (ContactDataException e) {
            detected = true;
        }

        System.out.println("bad json detected: "+detected);

        String afterJson = Files.readString(filePath,StandardCharsets.UTF_8);

        System.out.println("bad file preserved: " + brokenJson.equals(afterJson));

    }
}
