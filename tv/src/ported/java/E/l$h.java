package E;

/** FilteringLogManager.kt */
public final class l$h extends kotlin.jvm.internal.r implements B6.a {
    public final E.l e;

    public l$h(E.l item) {
        super(0);
        this.e = item;
    }

    public final E.l$d a() {
        E.l item = this.e;
        java.util.ArrayDeque arrayDeque = E.l.R1(item);
        Object object = arrayDeque.peekFirst();
        m6.n item2 = (m6.n) object;
        if (item2 == null) {
            return new E.l$d(0L, 0x186a0);
        }
        Object object2 = item2.c();
        Number number = (Number) object2;
        long value = number.longValue();
        long value2 = (value + 1L);
        return new E.l$d(value2, 0x186a0);
    }

    public Object invoke() {
        E.l$d item = this.a();
        return item;
    }
}
