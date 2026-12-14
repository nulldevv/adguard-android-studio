package o1;

/** DnsFilterMeta.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        o1.a item2 = this.b(item);
        return item2;
    }

    public o1.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            Boolean item = view.g("enabled");
            if (item == null) {
                return new o1.a(-1, false);
            }
            boolean flag = item.booleanValue();
            return new o1.a(-1, flag);
        }
        int value = integer.intValue();
        Boolean item2 = view.g("enabled");
        if (item2 == null) {
            return new o1.a(value, false);
        }
        boolean flag2 = item2.booleanValue();
        return new o1.a(value, flag2);
    }
}
