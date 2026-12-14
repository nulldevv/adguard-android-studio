package c1;

/** StatisticsManager.kt */
public final class n$n extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final long i;

    public n$n(c1.n item, long value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        c1.n item = this.e;
        java.util.HashSet hashSet = c1.n.m(item);
        long value = this.i;
        Long item2 = Long.valueOf(value);
        hashSet.add((Object) item2);
    }
}
