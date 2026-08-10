package com.xiaoyang.roadmap.week0405.labs;

import java.nio.file.Path;

public class PathLab {
    public static void main(String[] args) {
        Path projectPath = Path.of("").toAbsolutePath().normalize();; //获取当前绝对路径
        Path resolvedPath = projectPath.resolve("data").resolve("contacts.json");
        System.out.println("project: "+projectPath); //项目目录
        System.out.println("file name："+resolvedPath.getFileName());
        System.out.println("parent name："+resolvedPath.getParent().getFileName());
        System.out.println("absolute: "+resolvedPath.isAbsolute());
        System.out.println("relative："+projectPath.relativize(resolvedPath));
        Path path = projectPath.resolve(Path.of("data", "temp", "..", "contacts.json"));
        path = path.normalize();

        System.out.println("same after normalize: "+path.equals(resolvedPath));
    }
}
