package com.xiaoyang.roadmap.week0405.labs;

import com.xiaoyang.roadmap.week0405.entity.ContactEntity;
import com.xiaoyang.roadmap.week0405.storage.ContactJsonStore;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonFileLab {
    public static void main(String[] args) throws IOException {
        Path projectPath = Path.of("").toAbsolutePath().normalize();
        Path filePath = projectPath.resolve("data").resolve("contacts-lab.json");
        ContactEntity c1 = new ContactEntity("测试用例1","11111111111");
        ContactEntity c2 = new ContactEntity("测试用例2","12222222222");
        List<ContactEntity> list = new ArrayList<>();
        list.add(c1);
        list.add(c2);
        ContactJsonStore contactJsonStore = new ContactJsonStore();
        contactJsonStore.save(filePath,list);
        List<ContactEntity> restored = contactJsonStore.load(filePath);
        System.out.println(filePath.toAbsolutePath());
        System.out.println("loaded count：" + restored.size());
        System.out.println("round trip：" + list.equals(restored));
        System.out.println("first name :" + restored.getFirst().name());

    }
}
