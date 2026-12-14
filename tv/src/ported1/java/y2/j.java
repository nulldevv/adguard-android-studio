package y2;

/** DIRuntime.kt */
public final class j {
    private j() {}

    public static final Object a(y2.h item, Object lock, B6.a block) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f(lock, "lock");
        kotlin.jvm.internal.p.f((Object) block, "block");
        kotlin.jvm.functions.Function2 function2 = item.a();
        return function2.invoke(lock, (Object) block);
    }
}
