package com.xiaoyang.roadmap.week0405.labs;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class OptionalLab {
    public static void main(String[] args) {
        Map<String, String> contacts = Map.of(
                "13800000001", "测试用户A",
                "13900000002", "测试用户B"
        );
        System.out.println(findName(contacts,"13800000001").map(function).orElse("未找到"));
        System.out.println(findName(contacts,"13700000003").map(function).orElse("未找到"));
        System.out.println("姓名长度："+findName(contacts,"13800000001").map(String::length).orElse(0));
    }


    private static Optional<String> findName(Map<String, String> contacts, String phone){
        Optional<String> name = Optional.ofNullable(contacts.get(phone));
        return name;
    }
    private static Function<String,String> function = name->"找到："+name;
}
