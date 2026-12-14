package c1;

/** StatisticsManager.kt */
public final class n$x extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final L5.l i;
    public final String j;

    public n$x(c1.n item, L5.l item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        c1.n item = this.e;
        d1.k item2 = c1.n.p(item);
        L5.l item3 = this.i;
        String text = this.j;
        return item2.c(item3, text);
    }
}
