package G1;

/** PortRange_N85_7efee084.kt */
public final class w$a implements X3.a {
    public w$a() {}

    public w$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.w item2 = this.b(item);
        return item2;
    }

    public G1.w b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("firstPort");
        if (integer == null) {
            Integer integer2 = view.b("lastPort");
            if (integer2 == null) {
                return new G1.w(0, 0);
            }
            int value = integer2.intValue();
            return new G1.w(0, value);
        }
        int value2 = integer.intValue();
        Integer integer3 = view.b("lastPort");
        if (integer3 == null) {
            return new G1.w(value2, 0);
        }
        int value3 = integer3.intValue();
        return new G1.w(value2, value3);
    }
}
