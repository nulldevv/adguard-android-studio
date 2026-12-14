package o2;

/** KitDIRuntime.kt */
public final class a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final o2.a$b e;

    static {
        o2.a$b item = new o2.a$b();
        e = item;
    }

    public a$b() {
        super(1, t4.w.class, "getTypeHash", "getTypeHash(Ljava/lang/Object;)I", 1);
    }

    public final Integer invokeTyped(Object p0) {
        kotlin.jvm.internal.p.f(p0, "p0");
        int value = t4.w.a(p0);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        Integer integer = this.invokeTyped(object);
        return integer;
    }
}
