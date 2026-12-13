package p331f4;

import p323e7.Unit;
import p419n4.MigrationManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f4.b, reason: use source file name */
/* JADX INFO: compiled from: StorageBootstrapperImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lf4/b;", "Lf4/a;", "Ln4/h;", "migrationManager", "<init>", "(Ln4/h;)V", "Le7/E;", "a", "()V", "Ln4/h;", "", "b", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StorageBootstrapperImpl implements StorageBootstrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    public StorageBootstrapperImpl(MigrationManager migrationManager) {
        Intrinsics3.m34267g(migrationManager, "migrationManager");
        this.migrationManager = migrationManager;
        this.sync = new Object();
    }

    @Override // p331f4.StorageBootstrapper
    /* JADX INFO: renamed from: a */
    public void mo28160a() {
        synchronized (this.sync) {
            this.migrationManager.mo35393a();
            Unit unit = Unit.f31232a;
        }
    }
}
