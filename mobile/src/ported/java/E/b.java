package E;

/** FlmBootstrapAfterMigration.kt */
public final class b implements E.a {
    public final n4.h a;
    public final E.a b;

    public b(n4.h migrationManager, E.a bootstrap) {
        kotlin.jvm.internal.p.g((Object) migrationManager, "migrationManager");
        kotlin.jvm.internal.p.g((Object) bootstrap, "bootstrap");
        this.a = migrationManager;
        this.b = bootstrap;
    }

    public void a() {
        n4.h item = this.a;
        item.a();
        E.a item2 = this.b;
        item2.a();
    }
}
