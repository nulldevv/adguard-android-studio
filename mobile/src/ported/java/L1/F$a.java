package L1;

/** PortRange_N93_3707ec4543.kt */
public final class F$a implements X3.a {
    public F$a() {}

    public F$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.F item2 = this.b(item);
        return item2;
    }

    public L1.F b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("firstPort");
        if (integer == null) {
            Integer integer2 = view.b("lastPort");
            if (integer2 == null) {
                return new L1.F(0, 0);
            }
            int value = integer2.intValue();
            return new L1.F(0, value);
        }
        int value2 = integer.intValue();
        Integer integer3 = view.b("lastPort");
        if (integer3 == null) {
            return new L1.F(value2, 0);
        }
        int value3 = integer3.intValue();
        return new L1.F(value2, value3);
    }
}
