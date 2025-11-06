package edu.biwu.schema;

import java.util.ArrayList;
import java.util.List;

/**
 * Java中包的概念类似于XML中的命名空间的概念
 * 对于Java中的同名的类或接口
 * 我们一般通过包名来进行区分
 *   例如：java.util.List,包名就是 util
 *   例如：java.awt.List,包名就是 awt
 */
public class Demo {
    public static void main(String[] args) {
        java.util.List<String> list = new ArrayList<>();//不同包下同名的类或接口
        list.add("hello");

        java.awt.List awtList = new java.awt.List();
        awtList.add("hello");
        awtList.add("world");
    }
}
