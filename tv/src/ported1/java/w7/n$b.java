package w7;

/** IntegerLiteralTypeConstructor.kt */
public final class n$b extends kotlin.jvm.internal.r implements B6.a {
    public final w7.n e;

    public n$b(w7.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w7.n item = this.e;
        O6.h item2 = item.n();
        R6.e item3 = item2.x();
        I7.O item4 = item3.r();
        kotlin.jvm.internal.p.e((Object) item4, "getDefaultType(...)");
        I7.x0 item5 = I7.x0.IN_VARIANCE;
        w7.n item6 = this.e;
        I7.O item7 = w7.n.d(item6);
        I7.n0 item8 = new I7.n0(item5, (I7.G) item7);
        java.util.List list = n6.q.e((Object) item8);
        I7.O item9 = I7.p0.f(item4, list, (I7.d0) null, 2, (Object) null);
        I7.O[] array = new I7.O[] {item9};
        java.util.List list2 = n6.q.s((Object[]) array);
        w7.n item10 = this.e;
        boolean flag = w7.n.f(item10);
        if (flag) {
            return list2;
        }
        w7.n item11 = this.e;
        O6.h item12 = item11.n();
        I7.O item13 = item12.L();
        ((java.util.Collection) list2).add((Object) item13);
        return list2;
    }
}
