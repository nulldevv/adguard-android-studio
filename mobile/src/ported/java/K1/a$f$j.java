package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$f$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K1.a$f$j e;

    static {
        K1.a$f$j item = new K1.a$f$j();
        e = item;
    }

    public a$f$j() {
        super(1);
    }

    public final K1.a$h a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("creationTime");
        if (item == null) {
            return new K1.a$h(0L);
        }
        long value = item.longValue();
        return new K1.a$h(value);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        K1.a$h item2 = this.a(item);
        return item2;
    }
}
