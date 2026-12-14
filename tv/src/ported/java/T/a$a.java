package T;

/** FirewallSettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        T.a item2 = this.b(item);
        return item2;
    }

    public T.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.FirewallEnabled;
        String text = item.getIdentifier();
        Boolean item2 = view.g(text);
        J.b item3 = J.b.FirewallGlobalRuleEnabled;
        String text2 = item3.getIdentifier();
        Boolean item4 = view.g(text2);
        J.b item5 = J.b.FirewallCustomRuleEnabled;
        String text3 = item5.getIdentifier();
        Boolean item6 = view.g(text3);
        J.b item7 = J.b.FirewallGlobalRule;
        String text4 = item7.getIdentifier();
        F.B$a item8 = F.B.m;
        Object object = view.p(text4, (a3.a) item8);
        F.B item9 = (F.B) object;
        J.b item10 = J.b.FirewallCustomRules;
        String text5 = item10.getIdentifier();
        T.a$a$a item11 = T.a$a$a.e;
        java.util.List list = view.m(text5, (kotlin.jvm.functions.Function1) item11);
        if (list == null) {
            J.b item12 = J.b.FirewallNotificationsEnabled;
            String text6 = item12.getIdentifier();
            Boolean item13 = view.g(text6);
            J.b item14 = J.b.FirewallNotificationRules;
            String text7 = item14.getIdentifier();
            T.a$a$b item15 = T.a$a$b.e;
            java.util.List list2 = view.m(text7, (kotlin.jvm.functions.Function1) item15);
            if (list2 == null) {
                T.a item16 = new T.a(item2, item4, item6, item9, (java.util.List) null, item13, (java.util.List) null);
                return item16;
            }
            java.util.List list3 = n6.q.j0((Iterable) list2);
            T.a item17 = new T.a(item2, item4, item6, item9, (java.util.List) null, item13, list3);
            return item17;
        }
        java.util.List list4 = n6.q.j0((Iterable) list);
        J.b item18 = J.b.FirewallNotificationsEnabled;
        String text8 = item18.getIdentifier();
        Boolean item19 = view.g(text8);
        J.b item20 = J.b.FirewallNotificationRules;
        String text9 = item20.getIdentifier();
        T.a$a$b item21 = T.a$a$b.e;
        java.util.List list5 = view.m(text9, (kotlin.jvm.functions.Function1) item21);
        if (list5 == null) {
            T.a item22 = new T.a(item2, item4, item6, item9, list4, item19, (java.util.List) null);
            return item22;
        }
        java.util.List list6 = n6.q.j0((Iterable) list5);
        T.a item23 = new T.a(item2, item4, item6, item9, list4, item19, list6);
        return item23;
    }

    public final T.a c() {
        T.a item = new T.a((Boolean) null, (Boolean) null, (Boolean) null, (F.B) null, (java.util.List) null, (Boolean) null, (java.util.List) null);
        return item;
    }
}
