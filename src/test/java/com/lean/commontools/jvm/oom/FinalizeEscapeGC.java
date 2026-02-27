package com.lean.commontools.jvm.oom;

public class FinalizeEscapeGC {

    private static FinalizeEscapeGC SAVE_HOOK = null;

    private void isAlive() {
        System.out.println("yes, I'm still alive.");
    }

    @Override
    protected void finalize() throws Throwable {
        SAVE_HOOK = this;
        System.out.println("finalize method executed!");
    }

    /**
     * finalize method executed!
     * finalize method executed!
     * yes, I'm still alive.
     * no, I'm dead.
     */
    public static void main(String[] args) throws Throwable {
        SAVE_HOOK = new FinalizeEscapeGC();
        // 程序调用finalize方法，不影响jvm，jvm仍然认为次对象的finalize方法jvm未执行
        SAVE_HOOK.finalize();
        // 对象第一次被GC，执行finalize方法，finalize方法将外部引用指向自己，避免被GC
        SAVE_HOOK = null;
        System.gc();
        // 因为 finalizer 线程优先级低，等待0.5s
        Thread.sleep(500);
        if (SAVE_HOOK != null) {
            SAVE_HOOK.isAlive();
        } else {
            System.out.println("no, I'm dead.");
        }
        // 对象第二次被GC，不再执行finalize方法，被GC
        SAVE_HOOK = null;
        System.gc();
        // 因为 finalizer 线程优先级低，等待0.5s
        Thread.sleep(500);
        if (SAVE_HOOK != null) {
            SAVE_HOOK.isAlive();
        } else {
            System.out.println("no, I'm dead.");
        }

    }
}
