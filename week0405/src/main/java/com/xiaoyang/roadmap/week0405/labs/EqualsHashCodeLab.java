package com.xiaoyang.roadmap.week0405.labs;



import java.util.HashMap;
import java.util.Objects;

public class EqualsHashCodeLab {
    public static void main(String[] args) {
        PhoneNumber p1 = new PhoneNumber(111,111);
        PhoneNumber p2 = new PhoneNumber(111,111);
        HashMap<PhoneNumber,String> map = new HashMap<>();
        map.put(p1,"123");
        System.out.println("==: " + (p1 == p2));
        System.out.println("equals: " + p1.equals(p2));
        System.out.println("same hash: "
                + (p1.hashCode() == p2.hashCode()));
        System.out.println("map get: " + map.get(p2));

    }

}

class PhoneNumber{
    final private int countryCode;
    final private int number;

    PhoneNumber(int countryCode, int number) {
        this.countryCode = countryCode;
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumber other)) {
            return false;
        }
        //代码等价为
        // 1. 先判断类型
        //if (!(obj instanceof PhoneNumber)) {
        //    return false;
        //2. 再手动强制类型转换，赋给一个新的变量
        //PhoneNumber other = (PhoneNumber) obj;

        return Objects.equals(countryCode, other.countryCode)
                && Objects.equals(number, other.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(countryCode, number);
    }
}