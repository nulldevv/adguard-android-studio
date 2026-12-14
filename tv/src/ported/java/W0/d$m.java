package W0;

/** StatisticsManager.kt */
public final class d$m extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final java.util.Collection i;

    public d$m(W0.d item, java.util.Collection collection) {
        super(0);
        this.e = item;
        this.i = collection;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        W0.d item = this.e;
        java.util.HashSet hashSet = W0.d.g(item);
        java.util.Collection collection = this.i;
        ((java.util.AbstractCollection) hashSet).addAll(collection);
    }
}
