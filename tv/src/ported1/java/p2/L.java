package p2;

/** SerialWorkExecutor.kt */
public final class L {
    private L() {}

    public static final void a(p2.K item, B6.a block) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) block, "block");
        boolean flag = item.c();
        if (!flag) {
            ((p2.O) item).a(block);
            return;
        }
        block.invoke();
    }
}
