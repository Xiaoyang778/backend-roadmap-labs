package com.xiaoyang.roadmap.week0405.labs;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiaoyang.roadmap.week0405.entity.ContactEntity;

import java.util.ArrayList;
import java.util.List;

public class JacksonLab {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        ContactEntity c1 = new ContactEntity("王子阳","13333333333");
        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(c1);
        System.out.println(json);
        ContactEntity c2 = objectMapper.readValue(json,ContactEntity.class);
        System.out.println("same contact：" + c1.equals(c2));
        List<ContactEntity> list = new ArrayList<>();
        list.add(new ContactEntity("测试1","11111111111"));
        list.add(new ContactEntity("测试2","12222222222"));
        String restored = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(list);
        List<ContactEntity> listJson = objectMapper.readValue(restored,new TypeReference<List<ContactEntity>>(){});
        System.out.println("restored count："+listJson.size());
        System.out.println("first name："+listJson.get(0).name());
    }
}
