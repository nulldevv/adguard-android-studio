package G;

/** FilteringLogManager.kt */
public final class n$z extends kotlin.jvm.internal.r implements t7.a {
    public final G.n e;

    public n$z(G.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        C3.n item = G.n.Db();
        item.debug("Request \'provide filtering log events\' received");
        G.n item2 = this.e;
        java.util.ArrayDeque arrayDeque = G.n.zb(item2);
        return f7.q.Z0((Iterable) arrayDeque);
    }
}
