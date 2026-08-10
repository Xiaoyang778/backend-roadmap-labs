package com.xiaoyang.roadmap.week0203;

public enum GradeLevel {
    BEST(90,100),
    GOOD(80,90),
    GENERAL(70,80),
    OKAY(60,70),
    NO(0,60);
    final private int tail;
    final private int peak;

    GradeLevel(int tail, int peak) {
        this.peak = peak;
        this.tail = tail;
    }

    public int getTail() {
        return tail;
    }


    public int getPeak() {
        return peak;
    }

}
