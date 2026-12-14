package w8;

/** TypeDeserializer.kt */
public final class E$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w8.E e;

    public E$e(w8.E item) {
        super(1);
        this.e = item;
    }

    public final d8.q a(d8.q it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        w8.E item = this.e;
        w8.m item2 = w8.E.c(item);
        f8.g item3 = item2.j();
        return f8.f.j(it, item3);
    }

    public Object invoke(Object object) {
        d8.q item = (d8.q) object;
        d8.q item2 = this.a(item);
        return item2;
    }
}
