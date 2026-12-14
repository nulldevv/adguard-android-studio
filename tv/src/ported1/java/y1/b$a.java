package y1;

/** DnsServer_N91_98309020.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y1.b item2 = this.b(item);
        return item2;
    }

    public y1.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            String text = "Missing required field: id".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value = ((Number) integer).intValue();
        String text2 = view.o("name");
        if (text2 != null) {
            String text3 = view.o("type");
            if (text3 != null) {
                y1.a$a item = y1.a.Companion;
                y1.a item2 = item.a(text3);
                y1.b$a$a item3 = y1.b$a$a.e;
                java.util.List list = view.m("upstreams", (kotlin.jvm.functions.Function1) item3);
                if (list == null) {
                    java.util.List list2 = n6.q.m();
                    return new y1.b(value, text2, item2, list2);
                }
                java.util.List list3 = n6.q.j0((Iterable) list);
                if (list3 == null) {
                    java.util.List list4 = n6.q.m();
                    return new y1.b(value, text2, item2, list4);
                }
                return new y1.b(value, text2, item2, list3);
            }
            y1.a$a item4 = y1.a.Companion;
            y1.a item5 = item4.a("Regular");
            y1.b$a$a item6 = y1.b$a$a.e;
            java.util.List list5 = view.m("upstreams", (kotlin.jvm.functions.Function1) item6);
            if (list5 == null) {
                java.util.List list6 = n6.q.m();
                return new y1.b(value, text2, item5, list6);
            }
            java.util.List list7 = n6.q.j0((Iterable) list5);
            if (list7 == null) {
                java.util.List list8 = n6.q.m();
                return new y1.b(value, text2, item5, list8);
            }
            return new y1.b(value, text2, item5, list7);
        }
        String text4 = view.o("type");
        if (text4 != null) {
            y1.a$a item7 = y1.a.Companion;
            y1.a item8 = item7.a(text4);
            y1.b$a$a item9 = y1.b$a$a.e;
            java.util.List list9 = view.m("upstreams", (kotlin.jvm.functions.Function1) item9);
            if (list9 == null) {
                java.util.List list10 = n6.q.m();
                return new y1.b(value, "", item8, list10);
            }
            java.util.List list11 = n6.q.j0((Iterable) list9);
            if (list11 == null) {
                java.util.List list12 = n6.q.m();
                return new y1.b(value, "", item8, list12);
            }
            return new y1.b(value, "", item8, list11);
        }
        y1.a$a item10 = y1.a.Companion;
        y1.a item11 = item10.a("Regular");
        y1.b$a$a item12 = y1.b$a$a.e;
        java.util.List list13 = view.m("upstreams", (kotlin.jvm.functions.Function1) item12);
        if (list13 == null) {
            java.util.List list14 = n6.q.m();
            return new y1.b(value, "", item11, list14);
        }
        java.util.List list15 = n6.q.j0((Iterable) list13);
        if (list15 == null) {
            java.util.List list16 = n6.q.m();
            return new y1.b(value, "", item11, list16);
        }
        return new y1.b(value, "", item11, list15);
    }
}
