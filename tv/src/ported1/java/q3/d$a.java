package q3;

/** AndroidPlatformMigrationAdapterFactoryImpl.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o3.a e;
    public final h3.f i;
    public final p2.M j;

    public d$a(o3.a item, h3.f item2, p2.M item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final k3.a a(k3.c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        o3.a item = this.e;
        h3.f item2 = this.i;
        p2.M item3 = this.j;
        k3.b item4 = new k3.b(it, item, item2, item3);
        return item4;
    }

    public Object invoke(Object object) {
        k3.c item = (k3.c) object;
        k3.a item2 = this.a(item);
        return item2;
    }
}
