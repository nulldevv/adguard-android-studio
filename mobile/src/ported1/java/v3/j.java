package v3;

/** DIRuntime.kt */
public final class j {
    private j() {}

    public static final Object a(v3.h item, Object lock, t7.a block) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g(lock, "lock");
        kotlin.jvm.internal.p.g((Object) block, "block");
        kotlin.jvm.functions.Function2 function2 = item.a();
        return function2.invoke(lock, (Object) block);
    }
}
