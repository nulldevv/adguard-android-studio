package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z1.a$f$c e;

    static {
        z1.a$f$c item = new z1.a$f$c();
        e = item;
    }

    public a$f$c() {
        super(1);
    }

    public final z1.a$b a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new z1.a$b(0L);
        }
        long value = item.longValue();
        return new z1.a$b(value);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        z1.a$b item2 = this.a(item);
        return item2;
    }
}
