package p081J;

import p402p2.Threading;
import p443t3.InterfaceC7168a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J.k, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationStorageFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LJ/k;", "LJ/j;", "Lt3/a;", "ufsAdapter", "Lp2/M;", "threading", "<init>", "(Lt3/a;Lp2/M;)V", "LJ/i;", "a", "()LJ/i;", "Lt3/a;", "b", "Lp2/M;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExMigrationStorageFactoryImpl implements ImpExMigrationStorageFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC7168a ufsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threading threading;

    public ImpExMigrationStorageFactoryImpl(InterfaceC7168a ufsAdapter, Threading threading) {
        Intrinsics.m19859f(ufsAdapter, "ufsAdapter");
        Intrinsics.m19859f(threading, "threading");
        this.ufsAdapter = ufsAdapter;
        this.threading = threading;
    }

    @Override // p081J.ImpExMigrationStorageFactory
    /* JADX INFO: renamed from: a */
    public ImpExMigrationStorage mo2880a() {
        return new ImpExMigrationStorageImpl(this.ufsAdapter, this.threading);
    }
}
