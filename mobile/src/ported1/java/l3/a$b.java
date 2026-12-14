package l3;

/** KitDIRuntime.kt */
public final class a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public static final l3.a$b e;

    static {
        l3.a$b item = new l3.a$b();
        e = item;
    }

    public a$b() {
        super(1, x5.x.class, "getTypeHash", "getTypeHash(Ljava/lang/Object;)I", 1);
    }

    public final Integer invokeTyped(Object p0) {
        kotlin.jvm.internal.p.g(p0, "p0");
        int value = x5.x.a(p0);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        Integer integer = this.invokeTyped(object);
        return integer;
    }
}
