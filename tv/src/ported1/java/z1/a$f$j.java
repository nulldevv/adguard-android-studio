package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z1.a$f$j e;

    static {
        z1.a$f$j item = new z1.a$f$j();
        e = item;
    }

    public a$f$j() {
        super(1);
    }

    public final z1.a$h a(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new z1.a$h(0L);
        }
        long value = item.longValue();
        return new z1.a$h(value);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        z1.a$h item2 = this.a(item);
        return item2;
    }
}
