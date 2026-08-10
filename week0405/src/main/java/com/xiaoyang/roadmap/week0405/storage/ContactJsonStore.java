package com.xiaoyang.roadmap.week0405.storage;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiaoyang.roadmap.week0405.entity.ContactEntity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContactJsonStore {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void save(Path file, List<ContactEntity> contacts) throws IOException {
        validateContacts(file, contacts);//先检验传进来的数据是否规范

        Path parentPath = file.toAbsolutePath().getParent();

        if (!Files.exists(parentPath)){//为什么这里要创建路径 因为传输进来的文件路径是编的 不一定真的有这个路径 所以要创建
            Files.createDirectories(parentPath);
        }
        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(file,StandardCharsets.UTF_8,StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.CREATE,StandardOpenOption.WRITE)){
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(bufferedWriter,contacts);

        }
    }

    public List<ContactEntity> load(Path file) throws IOException {
        if (Files.notExists(file)) return new ArrayList<>(); //第一次运行文件还没被创建出来返回新数组

        String json = Files.readString(file, StandardCharsets.UTF_8); //将文件按照字符读进来
        if (json.isBlank()) return new ArrayList<>();//如果只有空行读不出数据也要返回新的数组

        List<ContactEntity> contacts;

        try{
            contacts = objectMapper.readValue(json, new TypeReference<List<ContactEntity>>() {});//将json转为对象
        }catch (JsonProcessingException e){//如果json文件中的json格式错误会抛出异常 然后在下面catch中输出信息
            throw new ContactDataException(file, e);
        }

        validateContacts(file, contacts);//检验数据是否规范 如果有误就会出现异常不会返回值
        return contacts;
    }

    private void validateContacts(Path file, List<ContactEntity> contacts) throws ContactDataException {

        if (contacts == null) {
            throw new ContactDataException(file, "JSON根节点不能为null");
        }

        Set<String> phones = new HashSet<>();

        for (ContactEntity contact : contacts) {
            if (contact == null) {
                throw new ContactDataException(file, "联系人记录不能为null");
            }

            if (!phones.add(contact.phone())) {
                throw new ContactDataException(file, "存在重复手机号");
            }
        }
    }
}
