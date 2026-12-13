package p018C;

import p413q3.MigrationManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C.b, reason: use source file name */
/* JADX INFO: compiled from: FlmBootstrapAfterMigration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LC/b;", "LC/a;", "Lq3/h;", "migrationManager", "bootstrap", "<init>", "(Lq3/h;LC/a;)V", "Lm6/E;", "a", "()V", "Lq3/h;", "b", "LC/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmBootstrapAfterMigration implements FlmBootstrap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FlmBootstrap bootstrap;

    public FlmBootstrapAfterMigration(MigrationManager migrationManager, FlmBootstrap bootstrap) {
        Intrinsics.m19859f(migrationManager, "migrationManager");
        Intrinsics.m19859f(bootstrap, "bootstrap");
        this.migrationManager = migrationManager;
        this.bootstrap = bootstrap;
    }

    @Override // p018C.FlmBootstrap
    /* JADX INFO: renamed from: a */
    public void mo453a() {
        this.migrationManager.mo21185a();
        this.bootstrap.mo453a();
    }
}
