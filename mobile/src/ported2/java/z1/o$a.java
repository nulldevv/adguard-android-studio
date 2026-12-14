package z1;

/** PortRange.kt */
public final class o$a implements X3.a {
    public o$a() {}

    public o$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        z1.o item2 = this.b(item);
        return item2;
    }

    public z1.o b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("firstPort");
        if (integer == null) {
            Integer integer2 = view.b("lastPort");
            if (integer2 == null) {
                return new z1.o(0, 0);
            }
            int value = integer2.intValue();
            return new z1.o(0, value);
        }
        int value2 = integer.intValue();
        Integer integer3 = view.b("lastPort");
        if (integer3 == null) {
            return new z1.o(value2, 0);
        }
        int value3 = integer3.intValue();
        return new z1.o(value2, value3);
    }
}
