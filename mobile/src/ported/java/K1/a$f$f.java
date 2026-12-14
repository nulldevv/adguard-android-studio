package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$f e;

    static {
        K1.a$f$f item = new K1.a$f$f();
        e = item;
    }

    public a$f$f() {
        super(1);
    }

    public final K1.a$e a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new K1.a$e(0L);
        }
        long value = item.longValue();
        return new K1.a$e(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$e item2 = this.a(item);
        return item2;
    }
}
