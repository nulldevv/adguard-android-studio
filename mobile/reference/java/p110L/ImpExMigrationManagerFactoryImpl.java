package p110L;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p407m3.Bus;
import p407m3.Threading;
import p408m4.IpcLocker;
import p419n4.C9679j;
import p419n4.MigrationManager;
import p419n4.MigrationManagerImpl;
import p459r0.AppMigrationAdapterFactory;
import p459r0.AppTimelineProvider;
import p459r0.NoOpCleanSlateExecutor;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.i, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationManagerFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LL/i;", "LL/h;", "Lm3/e;", "bus", "Lm4/a;", "ipcLocker", "Ln4/j;", "migrationRequisite", "Lr0/b;", "timelineProvider", "Lm3/N;", "threading", "<init>", "(Lm3/e;Lm4/a;Ln4/j;Lr0/b;Lm3/N;)V", "LL/j;", "storage", "Ln4/h;", "a", "(LL/j;)Ln4/h;", "Lm3/e;", "b", "Lm4/a;", "c", "Ln4/j;", DateTokenConverter.CONVERTER_KEY, "Lr0/b;", "e", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExMigrationManagerFactoryImpl implements ImpExMigrationManagerFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IpcLocker ipcLocker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C9679j migrationRequisite;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppTimelineProvider timelineProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Threading threading;

    public ImpExMigrationManagerFactoryImpl(Bus bus, IpcLocker ipcLocker, C9679j migrationRequisite, AppTimelineProvider timelineProvider, Threading threading) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(ipcLocker, "ipcLocker");
        Intrinsics3.m34267g(migrationRequisite, "migrationRequisite");
        Intrinsics3.m34267g(timelineProvider, "timelineProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.bus = bus;
        this.ipcLocker = ipcLocker;
        this.migrationRequisite = migrationRequisite;
        this.timelineProvider = timelineProvider;
        this.threading = threading;
    }

    @Override // p110L.ImpExMigrationManagerFactory
    /* JADX INFO: renamed from: a */
    public MigrationManager mo7321a(ImpExMigrationStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        AppMigrationAdapterFactory appMigrationAdapterFactoryMo7323b = storage.mo7323b();
        return new MigrationManagerImpl(this.bus, this.ipcLocker, this.migrationRequisite, this.timelineProvider.mo37696a(appMigrationAdapterFactoryMo7323b), this.timelineProvider.mo37697b(appMigrationAdapterFactoryMo7323b), NoOpCleanSlateExecutor.f39522a, this.threading);
    }
}
