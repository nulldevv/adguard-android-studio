package L1;

/** DnsServer_N93_3707ec4543.kt */
public final class j$a implements X3.a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.j item2 = this.b(item);
        return item2;
    }

    public L1.j b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            String text = "Missing required field: id".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value = ((Number) integer).intValue();
        String text2 = view.p("name");
        if (text2 != null) {
            String text3 = view.p("type");
            if (text3 != null) {
                L1.i$a item = L1.i.Companion;
                L1.i item2 = item.a(text3);
                L1.j$a$a item3 = L1.j$a$a.e;
                java.util.List list = view.m("upstreams", (kotlin.jvm.functions.Function1) item3);
                if (list == null) {
                    java.util.List list2 = f7.q.m();
                    return new L1.j(value, text2, item2, list2);
                }
                java.util.List list3 = f7.q.i0((Iterable) list);
                if (list3 == null) {
                    java.util.List list4 = f7.q.m();
                    return new L1.j(value, text2, item2, list4);
                }
                return new L1.j(value, text2, item2, list3);
            }
            L1.i$a item4 = L1.i.Companion;
            L1.i item5 = item4.a("Regular");
            L1.j$a$a item6 = L1.j$a$a.e;
            java.util.List list5 = view.m("upstreams", (kotlin.jvm.functions.Function1) item6);
            if (list5 == null) {
                java.util.List list6 = f7.q.m();
                return new L1.j(value, text2, item5, list6);
            }
            java.util.List list7 = f7.q.i0((Iterable) list5);
            if (list7 == null) {
                java.util.List list8 = f7.q.m();
                return new L1.j(value, text2, item5, list8);
            }
            return new L1.j(value, text2, item5, list7);
        }
        String text4 = view.p("type");
        if (text4 != null) {
            L1.i$a item7 = L1.i.Companion;
            L1.i item8 = item7.a(text4);
            L1.j$a$a item9 = L1.j$a$a.e;
            java.util.List list9 = view.m("upstreams", (kotlin.jvm.functions.Function1) item9);
            if (list9 == null) {
                java.util.List list10 = f7.q.m();
                return new L1.j(value, "", item8, list10);
            }
            java.util.List list11 = f7.q.i0((Iterable) list9);
            if (list11 == null) {
                java.util.List list12 = f7.q.m();
                return new L1.j(value, "", item8, list12);
            }
            return new L1.j(value, "", item8, list11);
        }
        L1.i$a item10 = L1.i.Companion;
        L1.i item11 = item10.a("Regular");
        L1.j$a$a item12 = L1.j$a$a.e;
        java.util.List list13 = view.m("upstreams", (kotlin.jvm.functions.Function1) item12);
        if (list13 == null) {
            java.util.List list14 = f7.q.m();
            return new L1.j(value, "", item11, list14);
        }
        java.util.List list15 = f7.q.i0((Iterable) list13);
        if (list15 == null) {
            java.util.List list16 = f7.q.m();
            return new L1.j(value, "", item11, list16);
        }
        return new L1.j(value, "", item11, list15);
    }
}
