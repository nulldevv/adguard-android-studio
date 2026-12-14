package X;

/** OutboundProxySettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        X.a item2 = this.b(item);
        return item2;
    }

    public X.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.OutboundProxyEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        J.b item3 = J.b.OutboundProxiesList;
        String text2 = item3.getIdentifier();
        X.a$a$a item4 = X.a$a$a.e;
        java.util.List list = view.m(text2, (kotlin.jvm.functions.Function1) item4);
        if (list == null) {
            J.b item5 = J.b.SelectedProxyId;
            String text3 = item5.getIdentifier();
            Integer integer = view.b(text3);
            J.b item6 = J.b.OutboundProxyAllowToFilterDnsRequests;
            String text4 = item6.getIdentifier();
            Boolean item7 = view.g(text4);
            J.b item8 = J.b.OutboundProxyPermissionsList;
            String text5 = item8.getIdentifier();
            X.a$a$b item9 = X.a$a$b.e;
            java.util.List list2 = view.m(text5, (kotlin.jvm.functions.Function1) item9);
            if (list2 == null) {
                X.a item10 = new X.a(item2, (java.util.List) null, integer, item7, (java.util.List) null);
                return item10;
            }
            java.util.List list3 = n6.q.j0((Iterable) list2);
            X.a item11 = new X.a(item2, (java.util.List) null, integer, item7, list3);
            return item11;
        }
        java.util.List list4 = n6.q.j0((Iterable) list);
        J.b item12 = J.b.SelectedProxyId;
        String text6 = item12.getIdentifier();
        Integer integer2 = view.b(text6);
        J.b item13 = J.b.OutboundProxyAllowToFilterDnsRequests;
        String text7 = item13.getIdentifier();
        Boolean item14 = view.g(text7);
        J.b item15 = J.b.OutboundProxyPermissionsList;
        String text8 = item15.getIdentifier();
        X.a$a$b item16 = X.a$a$b.e;
        java.util.List list5 = view.m(text8, (kotlin.jvm.functions.Function1) item16);
        if (list5 == null) {
            X.a item17 = new X.a(item2, list4, integer2, item14, (java.util.List) null);
            return item17;
        }
        java.util.List list6 = n6.q.j0((Iterable) list5);
        X.a item18 = new X.a(item2, list4, integer2, item14, list6);
        return item18;
    }

    public final X.a c() {
        X.a item = new X.a((Boolean) null, (java.util.List) null, (Integer) null, (Boolean) null, (java.util.List) null);
        return item;
    }
}
