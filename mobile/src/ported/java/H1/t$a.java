package H1;

/** PersistentOutboundProxyPermissionBundle_N86_4509e61d.kt */
public final class t$a implements X3.a {
    public t$a() {}

    public t$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.t item2 = this.b(item);
        return item2;
    }

    public H1.t b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        H1.t$a$a item = H1.t$a$a.e;
        java.util.List list = view.m("packageNames", (kotlin.jvm.functions.Function1) item);
        if (list == null) {
            java.util.List list2 = f7.q.m();
            Boolean item2 = view.g("processThroughOutboundProxy");
            return new H1.t(list2, item2);
        }
        java.util.List list3 = f7.q.i0((Iterable) list);
        if (list3 == null) {
            java.util.List list4 = f7.q.m();
            Boolean item3 = view.g("processThroughOutboundProxy");
            return new H1.t(list4, item3);
        }
        Boolean item4 = view.g("processThroughOutboundProxy");
        return new H1.t(list3, item4);
    }
}
