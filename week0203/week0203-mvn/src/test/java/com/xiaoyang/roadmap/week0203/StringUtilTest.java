package com.xiaoyang.roadmap.week0203;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class StringUtilTest {
    StringUtil stringUtil = new StringUtil();
    @Test
    public void getGreeting() {
        System.out.println(stringUtil.getGreeting());
    }

    @Test
    public void getGoodBay() {
        System.out.println(stringUtil.getGoodBay());

    }

    @Test
    public void sout() {

        Assertions.assertEquals(3,stringUtil.sout("123"));
    }
}