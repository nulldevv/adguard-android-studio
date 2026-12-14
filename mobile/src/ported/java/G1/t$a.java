package G1;

/** PersistentFilteringPermissionsBundle_N85_7efee084.kt */
public final class t$a implements X3.a {
    public t$a() {}

    public t$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.t item2 = this.b(item);
        return item2;
    }

    public G1.t b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G1.t$a$a item = G1.t$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("filterTraffic");
            Boolean item3 = view.g("blockAds");
            Boolean item4 = view.g("filterHttpsTraffic");
            return new G1.t(list2, item2, item3, item4);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item5 = view.g("filterTraffic");
            Boolean item6 = view.g("blockAds");
            Boolean item7 = view.g("filterHttpsTraffic");
            return new G1.t(list4, item5, item6, item7);
        }
        Boolean item8 = view.g("filterTraffic");
        Boolean item9 = view.g("blockAds");
        Boolean item10 = view.g("filterHttpsTraffic");
        return new G1.t(list3, item8, item9, item10);
    }
}
