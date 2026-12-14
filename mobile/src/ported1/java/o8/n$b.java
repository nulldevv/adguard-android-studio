package o8;

/** IntegerLiteralTypeConstructor.kt */
public final class n$b extends kotlin.jvm.internal.r implements t7.a {
    public final o8.n e;

    public n$b(o8.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        o8.n item = this.e;
        G7.h item2 = item.o();
        J7.e item3 = item2.x();
        A8.O item4 = item3.r();
        kotlin.jvm.internal.p.f((Object) item4, "getDefaultType(...)");
        A8.x0 item5 = A8.x0.IN_VARIANCE;
        o8.n item6 = this.e;
        A8.O item7 = o8.n.d(item6);
        A8.n0 item8 = new A8.n0(item5, (A8.G) item7);
        java.util.List list = f7.q.e((Object) item8);
        A8.O item9 = A8.p0.f(item4, list, (A8.d0) null, 2, (Object) null);
        A8.O[] array = new A8.O[] {item9};
        java.util.List list2 = f7.q.s((Object[]) array);
        o8.n item10 = this.e;
        boolean flag = o8.n.f(item10);
        if (flag) {
            return list2;
        }
        o8.n item11 = this.e;
        G7.h item12 = item11.o();
        A8.O item13 = item12.L();
        ((java.util.Collection) list2).add((Object) item13);
        return list2;
    }
}
