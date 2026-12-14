package C;

/** FlmBootstrapAfterMigration.kt */
public final class b implements C.a {
    public final q3.h a;
    public final C.a b;

    public b(q3.h migrationManager, C.a bootstrap) {
        kotlin.jvm.internal.p.f((Object) migrationManager, "migrationManager");
        kotlin.jvm.internal.p.f((Object) bootstrap, "bootstrap");
        this.a = migrationManager;
        this.b = bootstrap;
    }

    public void a() {
        q3.h item = this.a;
        item.a();
        C.a item2 = this.b;
        item2.a();
    }
}
