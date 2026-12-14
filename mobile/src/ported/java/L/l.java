package L;

/** ImpExMigrationStorageFactoryImpl.kt */
public final class l implements L.k {
    public final q4.a a;
    public final m3.N b;

    public l(q4.a ufsAdapter, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) ufsAdapter, "ufsAdapter");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = ufsAdapter;
        this.b = threading;
    }

    public L.j a() {
        q4.a item = this.a;
        m3.N item2 = this.b;
        L.m item3 = new L.m((l4.c) item, item2);
        return item3;
    }
}
