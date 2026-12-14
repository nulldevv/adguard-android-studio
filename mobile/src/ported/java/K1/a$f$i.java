package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$i e;

    static {
        K1.a$f$i item = new K1.a$f$i();
        e = item;
    }

    public a$f$i() {
        super(1);
    }

    public final K1.a$j a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new K1.a$j(0L);
        }
        long value = item.longValue();
        return new K1.a$j(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$j item2 = this.a(item);
        return item2;
    }
}
