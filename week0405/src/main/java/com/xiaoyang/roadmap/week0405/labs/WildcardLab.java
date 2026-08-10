package com.xiaoyang.roadmap.week0405.labs;

import java.util.ArrayList;
import java.util.List;

public class WildcardLab {
    public static void main(String[] args) {
        List<PersonalContact> l1 = new ArrayList<>();
        PersonalContact p1 = new PersonalContact("测试用户A");
        PersonalContact p2 = new PersonalContact("测试用户B");
        l1.add(p1);
        l1.add(p2);
        List<Contact> l2 = new ArrayList<>();
        printNames(l1);
        addPersonal(l2,new PersonalContact("p3"));

    }

    static void printNames(List<? extends Contact> contacts){

        for (Contact contact:contacts){
            System.out.println(contact.name);
        }
    }

    static void addPersonal(List<? super PersonalContact> contacts, PersonalContact contact){
        contacts.add(contact);
        System.out.println("all contacts size:"+contacts.size());
    }
}
class Contact{
    String name;
}
class PersonalContact extends Contact{
    public PersonalContact(String name) {
        super.name = name;
    }
}