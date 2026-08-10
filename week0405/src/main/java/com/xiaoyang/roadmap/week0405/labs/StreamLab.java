package com.xiaoyang.roadmap.week0405.labs;

import java.util.List;
import java.util.function.Predicate;

public class StreamLab {
    public static void main(String[] args) {
        List<String> phones = List.of(
                "13800000001",
                "123",
                "13900000002",
                "13800000001",
                " 13700000003 "
        );
        Predicate<String> predicate = phone->phone.matches("\\d{11}");

        List<String> result = phones.stream().
                map(String::trim).
                filter(predicate). //Stream<T> filter(Predicate<? super T> predicate); filter要求传入的参数，就是一个实现了 Predicate 接口的对象 所以可以将predicate::test简写
                distinct().
                sorted().
                map(StreamLab::mask).
                toList();
        System.out.println(result);
        System.out.println("valid count:"+result.size());
        System.out.println("has invalid: "+phones.stream().map(String::trim).anyMatch(predicate.negate())); //isValidPhone.negate() 表示对判断结果取反，即“不是有效手机号”。




    }

    private static String mask(String phone) {
        StringBuilder sb = new StringBuilder(phone);
        return sb.replace(3,7,"****").toString();
    }
}
