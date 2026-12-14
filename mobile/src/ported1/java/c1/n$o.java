package c1;

/** StatisticsManager.kt */
public final class n$o extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final java.util.Collection i;

    public n$o(c1.n item, java.util.Collection collection) {
        super(0);
        this.e = item;
        this.i = collection;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        c1.n item = this.e;
        java.util.HashSet hashSet = c1.n.m(item);
        java.util.Collection collection = this.i;
        ((java.util.AbstractCollection) hashSet).addAll(collection);
    }
}
