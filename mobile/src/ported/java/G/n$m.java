package G;

/** FilteringLogManager.kt */
public final class n$m extends kotlin.jvm.internal.r implements t7.a {
    public final G.n e;

    public n$m(G.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        G.n item = this.e;
        m3.H item2 = G.n.Gb(item);
        if (item2 == null) {
            G.n item3 = this.e;
            G.n.Lb(item3);
            return;
        }
        G.n item4 = this.e;
        m3.H item5 = G.n.Gb(item4);
        if (item5 == null) {
            G.n item6 = this.e;
            G.n.Lb(item6);
            return;
        }
        item5.cancel();
        G.n item7 = this.e;
        G.n.Lb(item7);
    }
}
