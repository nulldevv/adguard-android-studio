package J;

/** ImpExMigrationManagerFactoryImpl.kt */
public final class h implements J.g {
    public final p2.e a;
    public final p3.a b;
    public final q3.j c;
    public final m0.b d;
    public final p2.M e;

    public h(p2.e bus, p3.a ipcLocker, q3.j migrationRequisite, m0.b timelineProvider, p2.M threading) {
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) ipcLocker, "ipcLocker");
        kotlin.jvm.internal.p.f((Object) migrationRequisite, "migrationRequisite");
        kotlin.jvm.internal.p.f((Object) timelineProvider, "timelineProvider");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = bus;
        this.b = ipcLocker;
        this.c = migrationRequisite;
        this.d = timelineProvider;
        this.e = threading;
    }
}
