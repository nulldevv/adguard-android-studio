package G;

/** FilteringLogManager.kt */
public final class n$n extends kotlin.jvm.internal.r implements t7.a {
    public final G.n e;

    public n$n(G.n item) {
        super(0);
        this.e = item;
    }

    public final G.n$h a() {
        G.n item = this.e;
        java.util.ArrayDeque arrayDeque = G.n.zb(item);
        Object object = arrayDeque.peekFirst();
        e7.n item2 = (e7.n) object;
        if (item2 == null) {
            return new G.n$h(0L, 0x186a0);
        }
        Object object2 = item2.c();
        Number number = (Number) object2;
        long value = number.longValue();
        long value2 = (value + 1L);
        return new G.n$h(value2, 0x186a0);
    }

    public Object invoke() {
        G.n$h item = this.a();
        return item;
    }
}
