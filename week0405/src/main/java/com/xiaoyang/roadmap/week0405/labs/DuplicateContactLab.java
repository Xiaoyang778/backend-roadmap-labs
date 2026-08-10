package com.xiaoyang.roadmap.week0405.labs;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiaoyang.roadmap.week0405.entity.ContactEntity;
import com.xiaoyang.roadmap.week0405.storage.ContactDataException;
import com.xiaoyang.roadmap.week0405.storage.ContactJsonStore;

import javax.crypto.interfaces.PBEKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class DuplicateContactLab {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    public static void main(String[] args) throws IOException {

        ContactJsonStore contactJsonStore = new ContactJsonStore();
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path dataPath = projectPath.resolve("data");
        Path filePath = dataPath.resolve("duplicate-contacts-lab.json");
        ArrayList<ContactEntity> duplicateList = new ArrayList<>();
        duplicateList.add(new ContactEntity("测试数据A","11111111111"));
        duplicateList.add(new ContactEntity("测试数据B","11111111111"));
        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(duplicateList);
        Files.writeString(filePath,json,StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING,StandardOpenOption.CREATE,StandardOpenOption.WRITE);

        try {
            List<ContactEntity> restoredList = contactJsonStore.load(filePath);
        } catch (ContactDataException e) {
            System.out.println("duplicate load rejected: true");
        }

        String newJson = Files.readString(filePath,StandardCharsets.UTF_8);
        if (json.equals(newJson)){
            System.out.println("duplicate source preserved: true");
        }


        Path correctFilePath = dataPath.resolve("contacts-lab.json");
        String before = Files.readString(correctFilePath,StandardCharsets.UTF_8);

        try {
            contactJsonStore.save(correctFilePath,duplicateList);
        } catch (ContactDataException e) {
            System.out.println("duplicate save rejected: true");
        }

        String after = Files.readString(correctFilePath,StandardCharsets.UTF_8);

        if (before.equals(after)){
            System.out.println("valid file preserved: true");
        }

    }
}
