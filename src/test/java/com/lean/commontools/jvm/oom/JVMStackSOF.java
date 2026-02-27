package com.lean.commontools.jvm.oom;

public class JVMStackSOF {
    private int stackLength = 1;

    public static void main(String[] args) {
        JVMStackSOF jvmStackSOF = new JVMStackSOF();

        try {
            jvmStackSOF.stackLeak();
        } catch (Exception e) {
            System.out.println("stack length: " + jvmStackSOF.stackLength);
            throw e;
        }

    }

    private void stackLeak() {
        Object o = new Object();
        Long l = 1L;
        Long l2 = Long.MIN_VALUE;
        Long l3 = Long.MIN_VALUE;
        stackLength++;
        stackLeak();
    }

}
