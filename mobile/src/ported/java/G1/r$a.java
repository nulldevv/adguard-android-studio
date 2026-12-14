package G1;

/** PersistedFirewallNotificationRule_N85_50308a8e.kt */
public final class r$a implements X3.a {
    public r$a() {}

    public r$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.r item2 = this.b(item);
        return item2;
    }

    public G1.r b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G1.r$a$a item = G1.r$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("notificationEnabled");
            if (item2 == null) {
                return new G1.r(list2, true);
            }
            boolean flag = item2.booleanValue();
            return new G1.r(list2, flag);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item3 = view.g("notificationEnabled");
            if (item3 == null) {
                return new G1.r(list4, true);
            }
            boolean flag2 = item3.booleanValue();
            return new G1.r(list4, flag2);
        }
        Boolean item4 = view.g("notificationEnabled");
        if (item4 == null) {
            return new G1.r(list3, true);
        }
        boolean flag3 = item4.booleanValue();
        return new G1.r(list3, flag3);
    }
}
