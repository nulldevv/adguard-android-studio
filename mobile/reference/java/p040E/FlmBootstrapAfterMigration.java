package p040E;

import p419n4.MigrationManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E.b, reason: use source file name */
/* JADX INFO: compiled from: FlmBootstrapAfterMigration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LE/b;", "LE/a;", "Ln4/h;", "migrationManager", "bootstrap", "<init>", "(Ln4/h;LE/a;)V", "Le7/E;", "a", "()V", "Ln4/h;", "b", "LE/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmBootstrapAfterMigration implements FlmBootstrap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FlmBootstrap bootstrap;

    public FlmBootstrapAfterMigration(MigrationManager migrationManager, FlmBootstrap bootstrap) {
        Intrinsics3.m34267g(migrationManager, "migrationManager");
        Intrinsics3.m34267g(bootstrap, "bootstrap");
        this.migrationManager = migrationManager;
        this.bootstrap = bootstrap;
    }

    @Override // p040E.FlmBootstrap
    /* JADX INFO: renamed from: a */
    public void mo2138a() {
        this.migrationManager.mo35393a();
        this.bootstrap.mo2138a();
    }
}
