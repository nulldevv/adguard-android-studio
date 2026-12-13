package p110L;

import p407m3.Threading;
import p452q4.InterfaceC9980a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.l, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationStorageFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LL/l;", "LL/k;", "Lq4/a;", "ufsAdapter", "Lm3/N;", "threading", "<init>", "(Lq4/a;Lm3/N;)V", "LL/j;", "a", "()LL/j;", "Lq4/a;", "b", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExMigrationStorageFactoryImpl implements ImpExMigrationStorageFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9980a ufsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threading threading;

    public ImpExMigrationStorageFactoryImpl(InterfaceC9980a ufsAdapter, Threading threading) {
        Intrinsics3.m34267g(ufsAdapter, "ufsAdapter");
        Intrinsics3.m34267g(threading, "threading");
        this.ufsAdapter = ufsAdapter;
        this.threading = threading;
    }

    @Override // p110L.ImpExMigrationStorageFactory
    /* JADX INFO: renamed from: a */
    public ImpExMigrationStorage mo7324a() {
        return new ImpExMigrationStorageImpl(this.ufsAdapter, this.threading);
    }
}
