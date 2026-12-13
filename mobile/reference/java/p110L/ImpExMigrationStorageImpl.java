package p110L;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import p140O.ImpExAppMigrationAdapterFactory;
import p150P.InMemoryPreferencesAdapter;
import p320e4.SystemCallConfiguration;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.Threading;
import p459r0.AppMigrationAdapterFactory;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.m, reason: use source file name */
/* JADX INFO: compiled from: ImpExMigrationStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"LL/m;", "LL/j;", "Ll4/c;", "fsAdapter", "Lm3/N;", "threading", "<init>", "(Ll4/c;Lm3/N;)V", "Lr0/a;", "b", "()Lr0/a;", "Le7/E;", "a", "()V", "Ll4/c;", "Lm3/N;", "Ll4/e;", "c", "Ll4/e;", "tempRootDir", "Le4/f;", DateTokenConverter.CONVERTER_KEY, "Le4/f;", "systemCallConfiguration", "Ljava/util/HashMap;", "", "LP/a;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "preferencesMap", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExMigrationStorageImpl implements ImpExMigrationStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC9496e tempRootDir;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<String, InMemoryPreferencesAdapter> preferencesMap;

    public ImpExMigrationStorageImpl(InterfaceC9494c fsAdapter, Threading threading) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(threading, "threading");
        this.fsAdapter = fsAdapter;
        this.threading = threading;
        this.tempRootDir = fsAdapter.getVirtualRootDir().mo34367b("impex_space_" + System.currentTimeMillis());
        this.systemCallConfiguration = new SystemCallConfiguration();
        this.preferencesMap = new HashMap<>();
    }

    @Override // p110L.ImpExMigrationStorage
    /* JADX INFO: renamed from: a */
    public void mo7322a() {
        Iterator<T> it = this.systemCallConfiguration.m27615b().iterator();
        while (it.hasNext()) {
            ((InterfaceC10177a) it.next()).invoke();
        }
        this.fsAdapter.mo9416m(this.tempRootDir);
    }

    @Override // p110L.ImpExMigrationStorage
    /* JADX INFO: renamed from: b */
    public AppMigrationAdapterFactory mo7323b() {
        return new ImpExAppMigrationAdapterFactory(this.tempRootDir, this.systemCallConfiguration, this.preferencesMap, this.fsAdapter, this.threading);
    }
}
