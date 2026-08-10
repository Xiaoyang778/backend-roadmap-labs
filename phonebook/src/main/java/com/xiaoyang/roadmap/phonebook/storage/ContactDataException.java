package com.xiaoyang.roadmap.phonebook.storage;

import java.io.IOException;
import java.nio.file.Path;

public class ContactDataException extends IOException {

    public ContactDataException(Path file, Throwable cause) {

        super("通讯录数据无效或无法解析：" + file, cause);

    }

    public ContactDataException(Path file, String reason) {

        super("通讯录数据无效：" + reason + "；文件：" + file);

    }
}