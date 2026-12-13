package p081J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p370m0.AppTimelineProvider;
import p402p2.Bus;
import p402p2.Threading;
import p403p3.IpcLocker;
import p413q3.C6949j;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J.h, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationManagerFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LJ/h;", "LJ/g;", "Lp2/e;", "bus", "Lp3/a;", "ipcLocker", "Lq3/j;", "migrationRequisite", "Lm0/b;", "timelineProvider", "Lp2/M;", "threading", "<init>", "(Lp2/e;Lp3/a;Lq3/j;Lm0/b;Lp2/M;)V", "a", "Lp2/e;", "b", "Lp3/a;", "c", "Lq3/j;", DateTokenConverter.CONVERTER_KEY, "Lm0/b;", "e", "Lp2/M;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExMigrationManagerFactoryImpl implements ImpExMigrationManagerFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IpcLocker ipcLocker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C6949j migrationRequisite;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppTimelineProvider timelineProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Threading threading;

    public ImpExMigrationManagerFactoryImpl(Bus bus, IpcLocker ipcLocker, C6949j migrationRequisite, AppTimelineProvider timelineProvider, Threading threading) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(ipcLocker, "ipcLocker");
        Intrinsics.m19859f(migrationRequisite, "migrationRequisite");
        Intrinsics.m19859f(timelineProvider, "timelineProvider");
        Intrinsics.m19859f(threading, "threading");
        this.bus = bus;
        this.ipcLocker = ipcLocker;
        this.migrationRequisite = migrationRequisite;
        this.timelineProvider = timelineProvider;
        this.threading = threading;
    }
}
