package E7;

/** MemberDeserializer.kt */
public final class x$f extends kotlin.jvm.internal.r implements B6.a {
    public final E7.x e;
    public final E7.A i;
    public final s7.q j;
    public final E7.b k;
    public final int l;
    public final l7.u m;

    public x$f(E7.x item, E7.A item2, s7.q item3, E7.b item4, int value, l7.u item5) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = value;
        this.m = item5;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        E7.x item = this.e;
        E7.m item2 = E7.x.b(item);
        E7.k item3 = item2.c();
        E7.c item4 = item3.d();
        E7.A item5 = this.i;
        s7.q item6 = this.j;
        E7.b item7 = this.k;
        int value = this.l;
        l7.u item8 = this.m;
        java.util.List list = ((E7.f) item4).g(item5, item6, item7, value, item8);
        return n6.q.Z0((Iterable) list);
    }
}
