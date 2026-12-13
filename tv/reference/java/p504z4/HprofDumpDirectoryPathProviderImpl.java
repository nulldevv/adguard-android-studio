package p504z4;

import p393o3.InterfaceC6792c;
import p433s3.ProcessFileSystemAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z4.b, reason: use source file name */
/* JADX INFO: compiled from: HprofDumpDirectoryPathProviderImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m19802d2 = {"Lz4/b;", "Lz4/a;", "Ls3/d;", "fsAdapter", "<init>", "(Ls3/d;)V", "Lo3/c;", "a", "()Lo3/c;", "Ls3/d;", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HprofDumpDirectoryPathProviderImpl implements HprofDumpDirectoryPathProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    public HprofDumpDirectoryPathProviderImpl(ProcessFileSystemAdapter fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p504z4.HprofDumpDirectoryPathProvider
    /* JADX INFO: renamed from: a */
    public InterfaceC6792c mo26367a() {
        InterfaceC6792c interfaceC6792cMo18810e = this.fsAdapter.mo18810e();
        if (interfaceC6792cMo18810e == null) {
            return null;
        }
        InterfaceC6792c interfaceC6792cMo22546b = interfaceC6792cMo18810e.mo22546b("dump");
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            this.fsAdapter.mo18829n(interfaceC6792cMo22546b);
        }
        return interfaceC6792cMo22546b;
    }
}
