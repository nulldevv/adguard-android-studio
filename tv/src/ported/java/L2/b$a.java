package L2;

/** DnsServer.kt */
public final class b$a implements a3.a {
    public final K2.b e;

    public b$a(K2.b resolver) {
        kotlin.jvm.internal.p.f((Object) resolver, "resolver");
        this.e = resolver;
    }

    public Object a(f3.a item) {
        L2.b item2 = this.b(item);
        return item2;
    }

    public L2.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        L2.b$a$a item = L2.b$a$a.e;
        java.util.List list = view.m("upstreams", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            String text = view.o("name");
            Integer integer = view.b("id");
            K2.b item2 = this.e;
            String text2 = view.o("type");
            L2.c item3 = item2.a(text2);
            if (text != null) {
                if (integer == null) {
                    return new L2.b((java.util.List) null, text, -1, item3);
                }
                int value = integer.intValue();
                return new L2.b((java.util.List) null, text, value, item3);
            }
            if (integer == null) {
                return new L2.b((java.util.List) null, "", -1, item3);
            }
            int value2 = integer.intValue();
            return new L2.b((java.util.List) null, "", value2, item3);
        }
        java.util.List list2 = n6.q.j0((Iterable) list);
        String text3 = view.o("name");
        Integer integer2 = view.b("id");
        K2.b item4 = this.e;
        String text4 = view.o("type");
        L2.c item5 = item4.a(text4);
        if (text3 != null) {
            if (integer2 == null) {
                return new L2.b(list2, text3, -1, item5);
            }
            int value3 = integer2.intValue();
            return new L2.b(list2, text3, value3, item5);
        }
        if (integer2 == null) {
            return new L2.b(list2, "", -1, item5);
        }
        int value4 = integer2.intValue();
        return new L2.b(list2, "", value4, item5);
    }
}
