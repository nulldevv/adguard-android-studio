package W0;

/** StatisticsManager.kt */
public final class d$l extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final long i;

    public d$l(W0.d item, long value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        W0.d item = this.e;
        java.util.HashSet hashSet = W0.d.g(item);
        long value = this.i;
        Long item2 = Long.valueOf(value);
        hashSet.add((Object) item2);
    }
}
