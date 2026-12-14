package w8;

/** MemberDeserializer.kt */
public final class x$f extends kotlin.jvm.internal.r implements t7.a {
    public final w8.x e;
    public final w8.A i;
    public final k8.q j;
    public final w8.b k;
    public final int l;
    public final d8.u m;

    public x$f(w8.x item, w8.A item2, k8.q item3, w8.b item4, int value, d8.u item5) {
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
        w8.x item = this.e;
        w8.m item2 = w8.x.b(item);
        w8.k item3 = item2.c();
        w8.c item4 = item3.d();
        w8.A item5 = this.i;
        k8.q item6 = this.j;
        w8.b item7 = this.k;
        int value = this.l;
        d8.u item8 = this.m;
        java.util.List list = ((w8.f) item4).e(item5, item6, item7, value, item8);
        return f7.q.Z0((Iterable) list);
    }
}
