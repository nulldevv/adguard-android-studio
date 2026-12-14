package I3;

/** DnsServer.kt */
public final class b$a implements X3.a {
    public final H3.b e;

    public b$a(H3.b resolver) {
        kotlin.jvm.internal.p.g((Object) resolver, "resolver");
        this.e = resolver;
    }

    public Object a(c4.a item) {
        I3.b item2 = this.b(item);
        return item2;
    }

    public I3.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        I3.b$a$a item = I3.b$a$a.e;
        java.util.List list = view.m("upstreams", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            String text = view.p("name");
            Integer integer = view.b("id");
            H3.b item2 = this.e;
            String text2 = view.p("type");
            I3.c item3 = item2.a(text2);
            if (text != null) {
                if (integer == null) {
                    return new I3.b((java.util.List) null, text, -1, item3);
                }
                int value = integer.intValue();
                return new I3.b((java.util.List) null, text, value, item3);
            }
            if (integer == null) {
                return new I3.b((java.util.List) null, "", -1, item3);
            }
            int value2 = integer.intValue();
            return new I3.b((java.util.List) null, "", value2, item3);
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        String text3 = view.p("name");
        Integer integer2 = view.b("id");
        H3.b item4 = this.e;
        String text4 = view.p("type");
        I3.c item5 = item4.a(text4);
        if (text3 != null) {
            if (integer2 == null) {
                return new I3.b(list2, text3, -1, item5);
            }
            int value3 = integer2.intValue();
            return new I3.b(list2, text3, value3, item5);
        }
        if (integer2 == null) {
            return new I3.b(list2, "", -1, item5);
        }
        int value4 = integer2.intValue();
        return new I3.b(list2, "", value4, item5);
    }
}
