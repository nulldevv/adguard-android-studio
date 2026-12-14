package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$h e;

    static {
        K1.a$f$h item = new K1.a$f$h();
        e = item;
    }

    public a$f$h() {
        super(1);
    }

    public final K1.a$i a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new K1.a$i(0L);
        }
        long value = item.longValue();
        return new K1.a$i(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$i item2 = this.a(item);
        return item2;
    }
}
