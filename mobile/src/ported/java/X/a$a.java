package X;

/** FirewallSettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        X.a item2 = this.b(item);
        return item2;
    }

    public X.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.FirewallEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        L.c item3 = L.c.FirewallGlobalRuleEnabled;
        String text2 = item3.getIdentifier();
        Boolean item4 = view.g(text2);
        L.c item5 = L.c.FirewallCustomRuleEnabled;
        String text3 = item5.getIdentifier();
        Boolean item6 = view.g(text3);
        L.c item7 = L.c.FirewallGlobalRule;
        String text4 = item7.getIdentifier();
        H.B$a item8 = H.B.m;
        Object object = view.q(text4, (X3.a) item8);
        H.B item9 = (H.B) object;
        L.c item10 = L.c.FirewallCustomRules;
        String text5 = item10.getIdentifier();
        X.a$a$a item11 = X.a$a$a.e;
        java.util.List list = view.m(text5, (kotlin.jvm.functions.Function1) item11);
        if (list == null) {
            L.c item12 = L.c.FirewallNotificationsEnabled;
            String text6 = item12.getIdentifier();
            Boolean item13 = view.g(text6);
            L.c item14 = L.c.FirewallNotificationRules;
            String text7 = item14.getIdentifier();
            X.a$a$b item15 = X.a$a$b.e;
            java.util.List list2 = view.m(text7, (kotlin.jvm.functions.Function1) item15);
            if (list2 == null) {
                X.a item16 = new X.a(item2, item4, item6, item9, (java.util.List) null, item13, (java.util.List) null);
                return item16;
            }
            java.util.List list3 = f7.q.i0((Iterable) list2);
            X.a item17 = new X.a(item2, item4, item6, item9, (java.util.List) null, item13, list3);
            return item17;
        }
        java.util.List list4 = f7.q.i0((Iterable) list);
        L.c item18 = L.c.FirewallNotificationsEnabled;
        String text8 = item18.getIdentifier();
        Boolean item19 = view.g(text8);
        L.c item20 = L.c.FirewallNotificationRules;
        String text9 = item20.getIdentifier();
        X.a$a$b item21 = X.a$a$b.e;
        java.util.List list5 = view.m(text9, (kotlin.jvm.functions.Function1) item21);
        if (list5 == null) {
            X.a item22 = new X.a(item2, item4, item6, item9, list4, item19, (java.util.List) null);
            return item22;
        }
        java.util.List list6 = f7.q.i0((Iterable) list5);
        X.a item23 = new X.a(item2, item4, item6, item9, list4, item19, list6);
        return item23;
    }

    public final X.a c() {
        X.a item = new X.a((Boolean) null, (Boolean) null, (Boolean) null, (H.B) null, (java.util.List) null, (Boolean) null, (java.util.List) null);
        return item;
    }
}
