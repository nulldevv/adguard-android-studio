package G1;

/** PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
public final class u$a implements X3.a {
    public u$a() {}

    public u$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        G1.u item2 = this.b(item);
        return item2;
    }

    public G1.u b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G1.u$a$a item = G1.u$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("processThroughOutboundProxy");
            return new G1.u(list2, item2);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item3 = view.g("processThroughOutboundProxy");
            return new G1.u(list4, item3);
        }
        Boolean item4 = view.g("processThroughOutboundProxy");
        return new G1.u(list3, item4);
    }
}
