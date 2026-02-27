package com.lean.commontools.jvm.oom;

import java.util.HashSet;
import java.util.Set;

public class RuntimeConstantPoolOOM {
    public static void internTest(String[] args) {
        String str1 = new StringBuilder().append("你好").append("jvm").toString();
        // true:首次遇到，常量池记录string的地址值并返回
        System.out.println(str1.intern() == str1);

        String str2 = new StringBuilder().append("ja").append("va").toString();
        // false:java 之前已经记录在常量池，str2为新new对象，和常量池引用对象非同一对象。
        System.out.println(str2.intern() == str2);
    }

    /**
     *-XX:MaxMetaspaceSize=6m -Xmx128m
     */
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        int i = 0;
        while (true) {
            // jdk17中常量池已经转移到了heap，所以触发heap的oom
            set.add(String.valueOf(++i).intern());
        }
    }
}
