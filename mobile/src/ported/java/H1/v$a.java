package H1;

/** PortRange_N86_4509e61d.kt */
public final class v$a implements X3.a {
    public v$a() {}

    public v$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.v item2 = this.b(item);
        return item2;
    }

    public H1.v b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("firstPort");
        if (integer == null) {
            Integer integer2 = view.b("lastPort");
            if (integer2 == null) {
                return new H1.v(0, 0);
            }
            int value = integer2.intValue();
            return new H1.v(0, value);
        }
        int value2 = integer.intValue();
        Integer integer3 = view.b("lastPort");
        if (integer3 == null) {
            return new H1.v(value2, 0);
        }
        int value3 = integer3.intValue();
        return new H1.v(value2, value3);
    }
}
