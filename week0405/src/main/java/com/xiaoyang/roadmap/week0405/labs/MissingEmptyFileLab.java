package com.xiaoyang.roadmap.week0405.labs;

import com.xiaoyang.roadmap.week0405.entity.ContactEntity;
import com.xiaoyang.roadmap.week0405.storage.ContactJsonStore;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MissingEmptyFileLab {
    public static void main(String[] args) throws IOException {
        ContactJsonStore contactJsonStore = new ContactJsonStore();

        Path dataDirectory = Path.of("").toAbsolutePath().normalize().resolve("data");

        Files.createDirectories(dataDirectory);

        Path missingFile = dataDirectory.resolve("missing-contacts-lab.json");

        Path emptyFile = dataDirectory.resolve("empty-contacts-lab.json");

        Path blankFile = dataDirectory.resolve("blank-contacts-lab.json");

        Files.deleteIfExists(missingFile);

        Files.deleteIfExists(emptyFile);

        Files.deleteIfExists(blankFile);

        System.out.println("missing count:"+contactJsonStore.load(missingFile).size());

        Files.writeString(
                emptyFile,
                "",
                StandardCharsets.UTF_8
        );

        System.out.println("empty count:"+contactJsonStore.load(emptyFile).size());

        Files.writeString(
                blankFile,
                " \n \t ",
                StandardCharsets.UTF_8
        );

        System.out.println("blank count:"+contactJsonStore.load(blankFile).size());



        List<ContactEntity> list = contactJsonStore.load(missingFile);

        list.add(new ContactEntity("修改测试1","11111111111"));

        System.out.println("missing result mutable: " + (list.size() == 1));
    }
}
