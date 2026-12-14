package G;

/** FilteringLogManager.kt */
public final class n$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G.n$g e;

    public n$l(G.n$g item) {
        super(1);
        this.e = item;
    }

    public final void a(double value) {
        double value2 = z7.l.h(value, 0.0d, 1.0d);
        double value3 = (double) 40;
        double value4 = (double) 55;
        double value5 = (value4 * value2);
        double value6 = (value3 + value5);
        G.n$g item = this.e;
        item.d(value6);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        double value = number.doubleValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
