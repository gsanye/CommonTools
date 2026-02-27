package com.lean.commontools.jvm.oom;

import java.util.ArrayList;
import java.util.List;

public class HeapOOM {
    /**
     * -Xmx20m -Xms20m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=D:\donload
     */
    public static void main(String[] args) {
        List<OOMObject> list = new ArrayList<>();
        while (true) {
            list.add(new OOMObject());
        }
    }
    static class OOMObject {}
}
