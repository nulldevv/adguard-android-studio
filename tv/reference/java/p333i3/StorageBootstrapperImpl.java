package p333i3;

import p376m6.Unit;
import p413q3.MigrationManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i3.b, reason: use source file name */
/* JADX INFO: compiled from: StorageBootstrapperImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"Li3/b;", "Li3/a;", "Lq3/h;", "migrationManager", "<init>", "(Lq3/h;)V", "Lm6/E;", "a", "()V", "Lq3/h;", "", "b", "Ljava/lang/Object;", "sync", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StorageBootstrapperImpl implements StorageBootstrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MigrationManager migrationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    public StorageBootstrapperImpl(MigrationManager migrationManager) {
        Intrinsics.m19859f(migrationManager, "migrationManager");
        this.migrationManager = migrationManager;
        this.sync = new Object();
    }

    @Override // p333i3.StorageBootstrapper
    /* JADX INFO: renamed from: a */
    public void mo15617a() {
        synchronized (this.sync) {
            this.migrationManager.mo21185a();
            Unit unit = Unit.f18551a;
        }
    }
}
