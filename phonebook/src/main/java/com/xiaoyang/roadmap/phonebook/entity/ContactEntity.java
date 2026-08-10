package com.xiaoyang.roadmap.phonebook.entity;

public record ContactEntity(String name, String phone) {
    public ContactEntity {
        if (name == null) {
            throw new IllegalArgumentException("姓名不能为null");
        }

        name = name.trim();

        if (name.isEmpty()) {
            throw new IllegalArgumentException("姓名不能为空");
        }

        if (phone == null) {
            throw new IllegalArgumentException("手机号不能为null");
        }

        phone = phone.trim();

        if (!phone.matches("\\d{11}")) {
            throw new IllegalArgumentException(
                    "手机号必须是11位数字"
            );
        }
    }
}