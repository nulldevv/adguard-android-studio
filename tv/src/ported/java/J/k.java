package J;

/** ImpExMigrationStorageFactoryImpl.kt */
public final class k implements J.j {
    public final t3.a a;
    public final p2.M b;

    public k(t3.a ufsAdapter, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) ufsAdapter, "ufsAdapter");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = ufsAdapter;
        this.b = threading;
    }

    public J.i a() {
        t3.a item = this.a;
        p2.M item2 = this.b;
        J.l item3 = new J.l((o3.a) item, item2);
        return item3;
    }
}
