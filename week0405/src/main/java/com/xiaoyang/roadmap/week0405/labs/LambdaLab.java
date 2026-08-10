package com.xiaoyang.roadmap.week0405.labs;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaLab {
    private static List<String> phones = List.of(
            "13800000001",
            "123",
            "13900000002"
    );

    public static void main(String[] args) {
        Predicate<String> predicate = phone-> phone.length()==11;
        Function<String , String> function = phone->{
            StringBuilder sb = new StringBuilder(phone);
            return String.valueOf(sb.replace(3,7,"****"));
        };
        Consumer<String> consumer = System.out::println;
        for (String s:phones){
            if (predicate.test(s)){
                consumer.accept(function.apply(s));
            }else {
                consumer.accept("invalid:"+s);
            }
        }
    }
}
