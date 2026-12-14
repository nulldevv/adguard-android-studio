package H;

/** FirewallManagerImpl.kt */
public final class y$k extends kotlin.jvm.internal.r implements t7.a {
    public final H.y e;
    public final java.util.List i;

    public y$k(H.y item, java.util.List list) {
        super(0);
        this.e = item;
        this.i = list;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        H.y item = this.e;
        java.util.List list = this.i;
        java.util.List list2 = H.y.S2(item);
        java.util.List list3 = f7.q.b1((java.util.Collection) list2);
        list3.clear();
        list3.addAll((java.util.Collection) list);
        H.y.Eb(item, list3);
        H.y item2 = this.e;
        j3.a item3 = H.y.K1(item2);
        item3.g();
    }
}
