package p441p4;

import p397l4.InterfaceC9496e;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p4.c, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfiguratorStorageCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"Lp4/c;", "Lp4/a;", "Lp4/d;", "pfsAdapter", "<init>", "(Lp4/d;)V", "a", "Lp4/d;", "Ll4/e;", "()Ll4/e;", "logsDir", "", "b", "()Ljava/lang/String;", "currentLogFilePath", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class LoggerConfiguratorStorageCommonImpl implements InterfaceC9929a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter pfsAdapter;

    public LoggerConfiguratorStorageCommonImpl(ProcessFileSystemAdapter pfsAdapter) {
        Intrinsics3.m34267g(pfsAdapter, "pfsAdapter");
        this.pfsAdapter = pfsAdapter;
    }

    @Override // p441p4.InterfaceC9929a
    /* JADX INFO: renamed from: a */
    public InterfaceC9496e mo37247a() {
        return this.pfsAdapter.mo37249a();
    }

    @Override // p441p4.InterfaceC9929a
    /* JADX INFO: renamed from: b */
    public String mo37248b() {
        return mo37247a().mo34366a() + "/journal.log";
    }
}
