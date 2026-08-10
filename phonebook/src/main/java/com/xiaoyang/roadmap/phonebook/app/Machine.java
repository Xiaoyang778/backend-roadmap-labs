package com.xiaoyang.roadmap.phonebook.app;
import com.xiaoyang.roadmap.phonebook.entity.ContactEntity;
import com.xiaoyang.roadmap.phonebook.storage.ContactDataException;
import com.xiaoyang.roadmap.phonebook.storage.ContactJsonStore;
import java.io.*;
import java.nio.file.Path;
import java.util.*;

public class Machine {
    private final static ContactJsonStore CONTACT_STORE = new ContactJsonStore();
    private static final Map<String, ContactEntity> CONTACTS_BY_PHONE  = new HashMap<>();
    private static final Scanner sc = new Scanner(System.in);
    private static final Path file = Path.of("").toAbsolutePath().normalize().resolve("data").resolve("contacts.json");

    public static void main(String[] args){
        if (!initDatas()) {//函数返回Boolean 如果出现错误就返回flase 保证数据正确加载 不会进入退出菜单 保证错误的数据不会被保存
            sc.close();
            return;
        }

        while (true) {
            System.out.println("请选择操作");
            System.out.println("1：新增  2：删除  3：修改  4：查询  5：显示所有信息  0：退出");
            int selected = readInt();
            switch (selected) {
                case 0: saveDatas(); sc.close(); return;
                case 1: addDatas(); break;
                case 2: deleteDatas(); break;
                case 3: updateDatas(); break;
                case 4: searchDatas(); break;
                case 5: displayAllDatas(); break;
                default: System.out.println("输入无效，请重新选择"); break;
            }
        }
    }

    // ==================== 类型保护的输入方法 ====================

    private static int readInt() {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("请输入数字：");
                sc.next(); // 吃掉无效输入
            }
        }
    }

    private static long readLong() {
        while (true) {
            try {
                return sc.nextLong();
            } catch (InputMismatchException e) {
                System.out.print("请输入数字：");
                sc.next();
            }
        }
    }

    // ==================== 业务方法 ====================

    private static void addDatas() {
        while (true) {
            System.out.println("请输入姓名");
            String name = sc.next();
            System.out.println("请输入电话号码");
            String phoneNum = sc.next();

            if (CONTACTS_BY_PHONE.containsKey(phoneNum)) {
                System.out.println("通讯录中已经包含了这个电话号码，请重新输入！");
                System.out.println("退出请按下y，重新输入按其他按键");
                char c = sc.next().charAt(0);
                if (c == 'y' || c == 'Y') break;
                continue;
            }


            ContactEntity contact;
            try {
                contact = new ContactEntity(name,phoneNum);
            } catch (IllegalArgumentException e) {
                System.out.println("联系人信息无效：" + e.getMessage());
                return;
            }

            CONTACTS_BY_PHONE.put(contact.phone(), contact);
            System.out.println("添加成功！");
            return;
        }
    }

    private static boolean saveDatas(){
        List<ContactEntity> save = CONTACTS_BY_PHONE.values().stream().sorted(Comparator.comparing(ContactEntity::phone)).toList();

        try {
            CONTACT_STORE.save(file,save);

            System.out.println("已保存 " + save.size() + " 条联系人");

        } catch (IllegalArgumentException e) {

            System.err.println("联系人字段无效，未保存：" + e.getMessage());
            return false;

        } catch (IOException e) {

            System.err.println("保存通讯录失败：" + e.getMessage());
            return false;
        }

        return true;
    }

    public static boolean initDatas() {

        try {
            List<ContactEntity> loaded = CONTACT_STORE.load(file);

            CONTACTS_BY_PHONE.clear();

            for (ContactEntity contact:loaded){
                CONTACTS_BY_PHONE.put(contact.phone(), contact);
            }
            System.out.println("已加载 " + CONTACTS_BY_PHONE.size() + " 条联系人");
        } catch (ContactDataException e) {
            System.err.println("通讯录数据损坏，已停止启动。");
            System.err.println(e.getMessage());
            return false;
        } catch (IOException e) {
            System.err.println("读取通讯录文件失败，已停止启动。");
            System.err.println(e.getMessage());
            return false;
        }

        return true;
    }

    private static List<ContactEntity> search(long selected, String opera) {
        if (selected == 3) {
            return new ArrayList<>();
        }

        List<ContactEntity> res = new ArrayList<>();
        if (selected == 1) {
            System.out.println("请输入要" + opera + "的电话号：");
            String phoneNum = sc.next();
            System.out.println("查询到信息：");


            ContactEntity contact = CONTACTS_BY_PHONE.get(phoneNum);
            if (contact!=null) {
                res.add(contact);
            } else {
                System.out.println("共查询到0条数据");
            }

        } else if (selected == 2) {
            System.out.println("请输入要" + opera + "的姓名：");
            String name = sc.next();
            System.out.println("查询到信息：");
            res = CONTACTS_BY_PHONE
                    .values()
                    .stream()
                    .filter(contact->contact.name().equals(name))
                    .toList();
            System.out.println("共查询到" + res.size() + "条数据");

        }
        return res;
    }

    private static void searchDatas() {
        System.out.println("电话号搜索按1，姓名搜索按2，退出搜索按3");
        long selected = readLong();
        List<ContactEntity> res = search(selected, "搜索");
        int i = 0;
        for (ContactEntity contact: res){
            System.out.println(++i+": "+contact.name()+" " +contact.phone());
        }
    }

    private static void deleteDatas() {
        System.out.println("以电话号删除按1，以姓名删除按2，退出删除按3");
        long selected = readLong();
        if (selected == 3) return;

        List<ContactEntity> res = search(selected, "删除");
        if (res.isEmpty()) {
            System.out.println("未查询到信息，已退出");
            return;
        }
        if (selected == 1) {
            ContactEntity willDelete = res.getFirst();
            System.out.println("确认删除 " + willDelete.name() +" "+willDelete.phone() +" 的信息吗？");
            System.out.println("确认输入y/否则输入其他按键");
            char c = sc.next().charAt(0);
            if (c == 'y' || c == 'Y') {
                CONTACTS_BY_PHONE.remove(willDelete.phone());
                System.out.println("已删除！");
            }
        } else if (selected == 2) {
            int i = 1;
            for (ContactEntity contact : res) {
                System.out.println("序号:" + i + " 信息：" + contact.name() + " " + contact.phone());
                i++;
            }
            System.out.println("输入要删除的序号");
            int id;
            while (true) {
                id = readInt();
                if (id > 0 && id <= res.size()) {
                    break;
                }
                System.out.println("输入有误请重新输入");
                System.out.println("退出删除请输入-1");
                if (id == -1) {
                    return;
                }
            }
            ContactEntity willDelete = res.get(id - 1);
            System.out.println("确认删除 " + willDelete.name()+" "+willDelete.phone() + " 的信息吗？");
            System.out.println("确认输入y/否则输入其他按键");
            char c = sc.next().charAt(0);
            if (c == 'y' || c == 'Y') {
                CONTACTS_BY_PHONE.remove(willDelete.phone());
                System.out.println("已删除！");
            }
        }
    }

    private static void updateDatas() {
        System.out.println("以电话号修改按1，以姓名修改按2，退出修改按3");
        long selected = readLong();
        if (selected == 3) return;
        String newName;
        String newPhoneNum;

        List<ContactEntity> res = search(selected, "修改");
        if (res.isEmpty()) {
            System.out.println("未查询到信息，已退出");
            return;
        }
        if (selected == 1) {
            ContactEntity original = res.getFirst();
            System.out.println("确认修改 " + original.name()+" "+original.phone() + " 信息吗？");
            System.out.println("确认输入y，否则输入其他按键拒绝");
            char c = sc.next().charAt(0);
            if (c == 'y' || c == 'Y') {
                System.out.println("请输入新的姓名");
                newName = sc.next();
                System.out.println("请输入新的手机号");
                newPhoneNum = sc.next();

                updateContact(newName,newPhoneNum,original);
            }
        } else if (selected == 2) {
            int i = 1;
            for (ContactEntity contact : res) {
                System.out.println(i + " " + contact.name() + " " + contact.phone());
                i++;
            }
            System.out.println("输入要修改的序号");
            int id;
            while (true) {
                id = readInt();
                if (id > 0 && id <= res.size()) {
                    break;
                }
                System.out.println("输入有误请重新输入");
                System.out.println("退出修改请输入-1");
                if (id == -1) {
                    return;
                }
            }

            ContactEntity original = res.get(id-1);
            System.out.println("确认修改 " + original.name()+" "+original.phone() + " 的信息吗？");
            System.out.println("确认输入y/否则输入其他按键");
            char c = sc.next().charAt(0);
            if (c == 'y' || c == 'Y') {
                System.out.println("请输入新的姓名");
                newName = sc.next();
                System.out.println("请输入新的手机号");
                newPhoneNum = sc.next();

                updateContact(newName,newPhoneNum,original);
            }
        }
    }
    private static boolean updateContact(String newName,String newPhoneNum,ContactEntity original){

        ContactEntity updated;



        try {
            updated = new ContactEntity(newName,newPhoneNum);
        } catch (IllegalArgumentException e) {
            System.out.println("联系人信息无效：" + e.getMessage());
            return false;
        }
        boolean phoneChanged = !original.phone().equals(newPhoneNum);

        if (phoneChanged && CONTACTS_BY_PHONE.containsKey(newPhoneNum)){
            System.out.println("新手机号已被其他联系人使用！");
            return false;
        }

        CONTACTS_BY_PHONE.remove(original.phone());
        CONTACTS_BY_PHONE.put(updated.phone(), updated);

        System.out.println("已修改！");
        return true;
    }
    private static void displayAllDatas(){
        int i = 0;
        for (ContactEntity contact: CONTACTS_BY_PHONE.values()){
            System.out.println(++i+": "+contact.name()+" " +contact.phone());
        }
        System.out.println("共"+i+"条信息。");
    }
}
