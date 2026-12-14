package w8;

/** TypeDeserializer.kt */
public final class E$b extends kotlin.jvm.internal.r implements t7.a {
    public final w8.E e;
    public final d8.q i;

    public E$b(w8.E item, d8.q item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w8.E item = this.e;
        w8.m item2 = w8.E.c(item);
        w8.k item3 = item2.c();
        w8.c item4 = item3.d();
        d8.q item5 = this.i;
        w8.E item6 = this.e;
        w8.m item7 = w8.E.c(item6);
        f8.c item8 = item7.g();
        return ((w8.f) item4).g(item5, item8);
    }
}
