package m3;

/** SerialWorkExecutor.kt */
public final class M {
    private M() {}

    public static final void a(m3.L item, t7.a block) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) block, "block");
        boolean flag = item.c();
        if (!flag) {
            ((m3.P) item).d(block);
            return;
        }
        block.invoke();
    }
}
