package L1;

/** PersistentOutboundProxyPermissionBundle_N93_3707ec4543.kt */
public final class D$a implements X3.a {
    public D$a() {}

    public D$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.D item2 = this.b(item);
        return item2;
    }

    public L1.D b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.D$a$a item = L1.D$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("processThroughOutboundProxy");
            return new L1.D(list2, item2);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item3 = view.g("processThroughOutboundProxy");
            return new L1.D(list4, item3);
        }
        Boolean item4 = view.g("processThroughOutboundProxy");
        return new L1.D(list3, item4);
    }
}
