package p433s3;

import p393o3.InterfaceC6792c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.c, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfiguratorStorageCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"Ls3/c;", "Ls3/a;", "Ls3/d;", "pfsAdapter", "<init>", "(Ls3/d;)V", "a", "Ls3/d;", "Lo3/c;", "()Lo3/c;", "logsDir", "", "b", "()Ljava/lang/String;", "currentLogFilePath", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class LoggerConfiguratorStorageCommonImpl implements InterfaceC7058a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter pfsAdapter;

    public LoggerConfiguratorStorageCommonImpl(ProcessFileSystemAdapter pfsAdapter) {
        Intrinsics.m19859f(pfsAdapter, "pfsAdapter");
        this.pfsAdapter = pfsAdapter;
    }

    @Override // p433s3.InterfaceC7058a
    /* JADX INFO: renamed from: a */
    public InterfaceC6792c mo23867a() {
        return this.pfsAdapter.mo23869a();
    }

    @Override // p433s3.InterfaceC7058a
    /* JADX INFO: renamed from: b */
    public String mo23868b() {
        return mo23867a().mo22545a() + "/journal.log";
    }
}
