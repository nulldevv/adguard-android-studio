package b0;

/** OutboundProxySettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        b0.a item2 = this.b(item);
        return item2;
    }

    public b0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.OutboundProxyEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        L.c item3 = L.c.OutboundProxiesList;
        String text2 = item3.getIdentifier();
        b0.a$a$a item4 = b0.a$a$a.e;
        java.util.List list = view.m(text2, (kotlin.jvm.functions.Function1) item4);
        if (list == null) {
            L.c item5 = L.c.SelectedProxyId;
            String text3 = item5.getIdentifier();
            Integer integer = view.b(text3);
            L.c item6 = L.c.OutboundProxyAllowToFilterDnsRequests;
            String text4 = item6.getIdentifier();
            Boolean item7 = view.g(text4);
            L.c item8 = L.c.OutboundProxyPermissionsList;
            String text5 = item8.getIdentifier();
            b0.a$a$b item9 = b0.a$a$b.e;
            java.util.List list2 = view.m(text5, (kotlin.jvm.functions.Function1) item9);
            if (list2 == null) {
                b0.a item10 = new b0.a(item2, (java.util.List) null, integer, item7, (java.util.List) null);
                return item10;
            }
            java.util.List list3 = f7.q.i0((Iterable) list2);
            b0.a item11 = new b0.a(item2, (java.util.List) null, integer, item7, list3);
            return item11;
        }
        java.util.List list4 = f7.q.i0((Iterable) list);
        L.c item12 = L.c.SelectedProxyId;
        String text6 = item12.getIdentifier();
        Integer integer2 = view.b(text6);
        L.c item13 = L.c.OutboundProxyAllowToFilterDnsRequests;
        String text7 = item13.getIdentifier();
        Boolean item14 = view.g(text7);
        L.c item15 = L.c.OutboundProxyPermissionsList;
        String text8 = item15.getIdentifier();
        b0.a$a$b item16 = b0.a$a$b.e;
        java.util.List list5 = view.m(text8, (kotlin.jvm.functions.Function1) item16);
        if (list5 == null) {
            b0.a item17 = new b0.a(item2, list4, integer2, item14, (java.util.List) null);
            return item17;
        }
        java.util.List list6 = f7.q.i0((Iterable) list5);
        b0.a item18 = new b0.a(item2, list4, integer2, item14, list6);
        return item18;
    }

    public final b0.a c() {
        b0.a item = new b0.a((Boolean) null, (java.util.List) null, (Integer) null, (Boolean) null, (java.util.List) null);
        return item;
    }
}
