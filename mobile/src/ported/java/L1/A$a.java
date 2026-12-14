package L1;

/** PersistedFirewallNotificationRule_N93_3707ec4543.kt */
public final class A$a implements X3.a {
    public A$a() {}

    public A$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.A item2 = this.b(item);
        return item2;
    }

    public L1.A b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.A$a$a item = L1.A$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("notificationEnabled");
            if (item2 == null) {
                return new L1.A(list2, true);
            }
            boolean flag = item2.booleanValue();
            return new L1.A(list2, flag);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item3 = view.g("notificationEnabled");
            if (item3 == null) {
                return new L1.A(list4, true);
            }
            boolean flag2 = item3.booleanValue();
            return new L1.A(list4, flag2);
        }
        Boolean item4 = view.g("notificationEnabled");
        if (item4 == null) {
            return new L1.A(list3, true);
        }
        boolean flag3 = item4.booleanValue();
        return new L1.A(list3, flag3);
    }
}
