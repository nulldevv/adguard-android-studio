package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$a e;

    static {
        K1.a$f$a item = new K1.a$f$a();
        e = item;
    }

    public a$f$a() {
        super(1);
    }

    public final K1.a$g a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("startTime");
        if (item == null) {
            return new K1.a$g(0L);
        }
        long value = item.longValue();
        return new K1.a$g(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$g item2 = this.a(item);
        return item2;
    }
}
