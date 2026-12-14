package o1;

/** PersistentFilteringPermissionsBundle.kt */
public final class m$a implements a3.a {
    public m$a() {}

    public m$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        o1.m item2 = this.b(item);
        return item2;
    }

    public o1.m b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        o1.m$a$a item = o1.m$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = n6.q.m();
            Boolean item2 = view.g("filterTraffic");
            Boolean item3 = view.g("blockAds");
            Boolean item4 = view.g("filterHttpsTraffic");
            return new o1.m(list2, item2, item3, item4);
        }
        java.util.List list3 = n6.q.j0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = n6.q.m();
            Boolean item5 = view.g("filterTraffic");
            Boolean item6 = view.g("blockAds");
            Boolean item7 = view.g("filterHttpsTraffic");
            return new o1.m(list4, item5, item6, item7);
        }
        Boolean item8 = view.g("filterTraffic");
        Boolean item9 = view.g("blockAds");
        Boolean item10 = view.g("filterHttpsTraffic");
        return new o1.m(list3, item8, item9, item10);
    }
}
