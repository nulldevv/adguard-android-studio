package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z1.a$f$i e;

    static {
        z1.a$f$i item = new z1.a$f$i();
        e = item;
    }

    public a$f$i() {
        super(1);
    }

    public final z1.a$j a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new z1.a$j(0L);
        }
        long value = item.longValue();
        return new z1.a$j(value);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        z1.a$j item2 = this.a(item);
        return item2;
    }
}
