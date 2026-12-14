package g1;

/** DnsFilterMeta.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        g1.a item2 = this.b(item);
        return item2;
    }

    public g1.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            Boolean item = view.g("enabled");
            if (item == null) {
                return new g1.a(-1, false);
            }
            boolean flag = item.booleanValue();
            return new g1.a(-1, flag);
        }
        int value = integer.intValue();
        Boolean item2 = view.g("enabled");
        if (item2 == null) {
            return new g1.a(value, false);
        }
        boolean flag2 = item2.booleanValue();
        return new g1.a(value, flag2);
    }
}
