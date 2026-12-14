package n4;

/** AndroidPlatformMigrationAdapterFactoryImpl.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final l4.c e;
    public final e4.f i;
    public final m3.N j;

    public d$a(l4.c item, e4.f item2, m3.N item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final h4.a a(h4.c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        l4.c item = this.e;
        e4.f item2 = this.i;
        m3.N item3 = this.j;
        h4.b item4 = new h4.b(it, item, item2, item3);
        return item4;
    }

    public Object invoke(Object object) {
        h4.c item = (h4.c) object;
        h4.a item2 = this.a(item);
        return item2;
    }
}
