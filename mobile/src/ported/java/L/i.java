package L;

/** ImpExMigrationManagerFactoryImpl.kt */
public final class i implements L.h {
    public final m3.e a;
    public final m4.a b;
    public final n4.j c;
    public final r0.b d;
    public final m3.N e;

    public i(m3.e bus, m4.a ipcLocker, n4.j migrationRequisite, r0.b timelineProvider, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) ipcLocker, "ipcLocker");
        kotlin.jvm.internal.p.g((Object) migrationRequisite, "migrationRequisite");
        kotlin.jvm.internal.p.g((Object) timelineProvider, "timelineProvider");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = bus;
        this.b = ipcLocker;
        this.c = migrationRequisite;
        this.d = timelineProvider;
        this.e = threading;
    }

    public n4.h a(L.j storage) {
        kotlin.jvm.internal.p.g((Object) storage, "storage");
        r0.a item = storage.b();
        m3.e item2 = this.a;
        m4.a item3 = this.b;
        n4.j item4 = this.c;
        r0.b item5 = this.d;
        n4.m item6 = item5.a(item);
        r0.b item7 = this.d;
        n4.f item8 = item7.b((n4.g) item);
        r0.k item9 = r0.k.a;
        m3.N item10 = this.e;
        n4.i item11 = new n4.i(item2, item3, item4, item6, item8, (n4.e) item9, item10);
        return item11;
    }
}
