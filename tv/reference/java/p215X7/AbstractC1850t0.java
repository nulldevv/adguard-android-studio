package p215X7;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.t0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"LX7/t0;", "LX7/y;", "LX7/U;", "LX7/i0;", "<init>", "()V", "Lm6/E;", "dispose", "", "toString", "()Ljava/lang/String;", "LX7/u0;", "k", "LX7/u0;", "u", "()LX7/u0;", "v", "(LX7/u0;)V", "job", "", "f", "()Z", "isActive", "LX7/y0;", "b", "()LX7/y0;", "list", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class AbstractC1850t0 extends CompletionHandler2 implements Job2, InterfaceC1828i0 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public C1852u0 job;

    @Override // p215X7.InterfaceC1828i0
    /* JADX INFO: renamed from: b */
    public C1860y0 getList() {
        return null;
    }

    @Override // p215X7.Job2
    public void dispose() {
        m8017u().m8053r0(this);
    }

    @Override // p215X7.InterfaceC1828i0
    /* JADX INFO: renamed from: f */
    public boolean getIsActive() {
        return true;
    }

    @Override // p267c8.LockFreeLinkedList3
    public String toString() {
        return DebugStrings.m7841a(this) + '@' + DebugStrings.m7842b(this) + "[job@" + DebugStrings.m7842b(m8017u()) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final C1852u0 m8017u() {
        C1852u0 c1852u0 = this.job;
        if (c1852u0 != null) {
            return c1852u0;
        }
        Intrinsics.m19876w("job");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final void m8018v(C1852u0 c1852u0) {
        this.job = c1852u0;
    }
}
