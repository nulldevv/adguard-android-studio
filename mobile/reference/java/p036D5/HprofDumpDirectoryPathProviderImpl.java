package p036D5;

import p397l4.InterfaceC9496e;
import p441p4.ProcessFileSystemAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D5.b, reason: use source file name */
/* JADX INFO: compiled from: HprofDumpDirectoryPathProviderImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m34209d2 = {"LD5/b;", "LD5/a;", "Lp4/d;", "fsAdapter", "<init>", "(Lp4/d;)V", "Ll4/e;", "a", "()Ll4/e;", "Lp4/d;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HprofDumpDirectoryPathProviderImpl implements HprofDumpDirectoryPathProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    public HprofDumpDirectoryPathProviderImpl(ProcessFileSystemAdapter fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p036D5.HprofDumpDirectoryPathProvider
    /* JADX INFO: renamed from: a */
    public InterfaceC9496e mo1809a() {
        InterfaceC9496e interfaceC9496eMo9407d = this.fsAdapter.mo9407d();
        if (interfaceC9496eMo9407d == null) {
            return null;
        }
        InterfaceC9496e interfaceC9496eMo34367b = interfaceC9496eMo9407d.mo34367b("dump");
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            this.fsAdapter.mo9409f(interfaceC9496eMo34367b);
        }
        return interfaceC9496eMo34367b;
    }
}
