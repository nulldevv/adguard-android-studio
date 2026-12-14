package t4;

/** MemCache.kt */
public final class n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p2.M e;

    public n$a(p2.M item) {
        super(1);
        this.e = item;
    }

    public final void a(B6.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        p2.M item = this.e;
        p2.K item2 = item.a();
        p2.L.a(item2, it);
    }

    public Object invoke(Object object) {
        B6.a item = (B6.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
