package o1;

/** PortRange.kt */
public final class o$a implements a3.a {
    public o$a() {}

    public o$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        o1.o item2 = this.b(item);
        return item2;
    }

    public o1.o b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Integer integer = view.b("firstPort");
        if (integer == null) {
            Integer integer2 = view.b("lastPort");
            if (integer2 == null) {
                return new o1.o(0, 0);
            }
            int value = integer2.intValue();
            return new o1.o(0, value);
        }
        int value2 = integer.intValue();
        Integer integer3 = view.b("lastPort");
        if (integer3 == null) {
            return new o1.o(value2, 0);
        }
        int value3 = integer3.intValue();
        return new o1.o(value2, value3);
    }
}
