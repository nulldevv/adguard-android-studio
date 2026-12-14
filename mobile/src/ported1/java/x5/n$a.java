package x5;

/** MemCache.kt */
public final class n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final m3.N e;

    public n$a(m3.N item) {
        super(1);
        this.e = item;
    }

    public final void a(t7.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        m3.N item = this.e;
        m3.L item2 = item.a();
        m3.M.a(item2, it);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
