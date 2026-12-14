package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$d e;

    static {
        K1.a$f$d item = new K1.a$f$d();
        e = item;
    }

    public a$f$d() {
        super(1);
    }

    public final K1.a$c a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new K1.a$c(0L);
        }
        long value = item.longValue();
        return new K1.a$c(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$c item2 = this.a(item);
        return item2;
    }
}
