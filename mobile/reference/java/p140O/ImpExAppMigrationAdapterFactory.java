package p140O;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p150P.InMemoryPreferencesAdapter;
import p150P.TempDatabaseAdapter;
import p150P.TempFileSystemAdapter;
import p320e4.SystemCallConfiguration;
import p323e7.NoWhenBranchMatchedException;
import p330f3.FlmAdapters;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.Threading;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p459r0.AppMigrationAdapterFactory;
import p459r0.FlmMigrationPreset;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O.a, reason: use source file name */
/* JADX INFO: compiled from: ImpExAppMigrationAdapterFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001\u001fB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(¨\u0006+"}, m34209d2 = {"LO/a;", "Lr0/a;", "Ll4/e;", "virtualRootDir", "Le4/f;", "systemCallConfiguration", "", "", "LP/a;", "preferencesMap", "Ll4/c;", "fsAdapter", "Lm3/N;", "threading", "<init>", "(Ll4/e;Le4/f;Ljava/util/Map;Ll4/c;Lm3/N;)V", "Lo4/c;", "info", "Lo4/b;", "e", "(Lo4/c;)Lo4/b;", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)Lo4/b;", "Lr0/f;", "preset", "Lf3/d;", "c", "(Lr0/f;)Lf3/d;", "Lh4/c;", "Lh4/a;", "a", "(Lh4/c;)Lh4/a;", DateTokenConverter.CONVERTER_KEY, "()Ll4/c;", "Ll4/e;", "Le4/f;", "Ljava/util/Map;", "Lm3/N;", "LP/c;", "LP/c;", "virtualFsAdapter", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExAppMigrationAdapterFactory implements AppMigrationAdapterFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9496e virtualRootDir;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SystemCallConfiguration systemCallConfiguration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<String, InMemoryPreferencesAdapter> preferencesMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TempFileSystemAdapter virtualFsAdapter;

    public ImpExAppMigrationAdapterFactory(InterfaceC9496e virtualRootDir, SystemCallConfiguration systemCallConfiguration, Map<String, InMemoryPreferencesAdapter> preferencesMap, InterfaceC9494c fsAdapter, Threading threading) {
        Intrinsics3.m34267g(virtualRootDir, "virtualRootDir");
        Intrinsics3.m34267g(systemCallConfiguration, "systemCallConfiguration");
        Intrinsics3.m34267g(preferencesMap, "preferencesMap");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(threading, "threading");
        this.virtualRootDir = virtualRootDir;
        this.systemCallConfiguration = systemCallConfiguration;
        this.preferencesMap = preferencesMap;
        this.threading = threading;
        this.virtualFsAdapter = new TempFileSystemAdapter(fsAdapter, virtualRootDir);
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: a */
    public DatabaseAdapter mo9076a(DatabaseInfo info) {
        Intrinsics3.m34267g(info, "info");
        return new TempDatabaseAdapter(this.virtualFsAdapter, this.systemCallConfiguration, this.threading);
    }

    @Override // p459r0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: b */
    public PreferencesAdapter mo9077b(String name) {
        Intrinsics3.m34267g(name, "name");
        Map<String, InMemoryPreferencesAdapter> map = this.preferencesMap;
        InMemoryPreferencesAdapter inMemoryPreferencesAdapter = map.get(name);
        if (inMemoryPreferencesAdapter == null) {
            inMemoryPreferencesAdapter = new InMemoryPreferencesAdapter();
            map.put(name, inMemoryPreferencesAdapter);
        }
        return inMemoryPreferencesAdapter;
    }

    @Override // p459r0.AppMigrationAdapterFactory
    /* JADX INFO: renamed from: c */
    public FlmAdapters mo9078c(FlmMigrationPreset preset) {
        Intrinsics3.m34267g(preset, "preset");
        return null;
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: d */
    public InterfaceC9494c mo9079d() {
        return this.virtualFsAdapter;
    }

    @Override // p419n4.InterfaceC9676g
    /* JADX INFO: renamed from: e */
    public PreferencesAdapter mo9080e(AbstractC9808c info) {
        Intrinsics3.m34267g(info, "info");
        if (!(info instanceof AbstractC9808c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        String str = ((AbstractC9808c.a) info).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        if (str == null) {
            str = "default";
        }
        return mo9077b(str);
    }
}
