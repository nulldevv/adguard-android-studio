package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z1.a$f$a e;

    static {
        z1.a$f$a item = new z1.a$f$a();
        e = item;
    }

    public a$f$a() {
        super(1);
    }

    public final z1.a$g a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Long item = view.a("startTime");
        if (item == null) {
            return new z1.a$g(0L);
        }
        long value = item.longValue();
        return new z1.a$g(value);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        z1.a$g item2 = this.a(item);
        return item2;
    }
}
