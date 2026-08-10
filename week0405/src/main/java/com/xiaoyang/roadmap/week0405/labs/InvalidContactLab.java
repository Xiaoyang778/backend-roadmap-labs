package com.xiaoyang.roadmap.week0405.labs;

import com.xiaoyang.roadmap.week0405.entity.ContactEntity;
import com.xiaoyang.roadmap.week0405.storage.ContactDataException;
import com.xiaoyang.roadmap.week0405.storage.ContactJsonStore;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class InvalidContactLab {

    public static void main(String[] args) throws IOException {

        ContactJsonStore contactJsonStore = new ContactJsonStore();
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path dataPath = projectPath.resolve("data");
        Path filePath = dataPath.resolve("invalid-contacts-lab.json");

        try {
            new ContactEntity("", "13800000001");
        } catch (IllegalArgumentException e) {
            // 检测成功
            System.out.println("blank name rejected: true");
        }

        try {
            new ContactEntity("测试用户A", "123");
        } catch (IllegalArgumentException e) {
            // 检测成功
            System.out.println("invalid phone rejected: true");
        }

        String beforeJson = Files.readString(filePath, StandardCharsets.UTF_8);
        try {
            contactJsonStore.load(filePath);
        } catch (ContactDataException e) {
            System.out.println("invalid json data detected: true");
        }

        String afterJson = Files.readString(filePath,StandardCharsets.UTF_8);

        if (beforeJson.equals(afterJson)){
            System.out.println("invalid file preserved: true");
        }

    }
}
