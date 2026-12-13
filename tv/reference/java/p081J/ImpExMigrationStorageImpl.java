package p081J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import p323h3.SystemCallConfiguration;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J.l, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"LJ/l;", "LJ/i;", "Lo3/a;", "fsAdapter", "Lp2/M;", "threading", "<init>", "(Lo3/a;Lp2/M;)V", "a", "Lo3/a;", "b", "Lp2/M;", "Lo3/c;", "c", "Lo3/c;", "tempRootDir", "Lh3/f;", DateTokenConverter.CONVERTER_KEY, "Lh3/f;", "systemCallConfiguration", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "preferencesMap", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExMigrationStorageImpl implements ImpExMigrationStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC6792c tempRootDir;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<String, Object> preferencesMap;

    public ImpExMigrationStorageImpl(InterfaceC6790a fsAdapter, Threading threading) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(threading, "threading");
        this.fsAdapter = fsAdapter;
        this.threading = threading;
        this.tempRootDir = fsAdapter.mo18832q().mo22546b("impex_space_" + System.currentTimeMillis());
        this.systemCallConfiguration = new SystemCallConfiguration();
        this.preferencesMap = new HashMap<>();
    }
}
