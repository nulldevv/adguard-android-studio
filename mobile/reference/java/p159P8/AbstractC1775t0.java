package p159P8;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P8.t0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LP8/t0;", "LP8/y;", "LP8/U;", "LP8/i0;", "<init>", "()V", "Le7/E;", "dispose", "", "toString", "()Ljava/lang/String;", "LP8/u0;", "k", "LP8/u0;", "u", "()LP8/u0;", "v", "(LP8/u0;)V", "job", "", "f", "()Z", "isActive", "LP8/y0;", "b", "()LP8/y0;", "list", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractC1775t0 extends CompletionHandler2 implements Job2, InterfaceC1753i0 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public C1777u0 job;

    @Override // p159P8.InterfaceC1753i0
    /* JADX INFO: renamed from: b */
    public C1785y0 getList() {
        return null;
    }

    @Override // p159P8.Job2
    public void dispose() {
        m10028u().m10064r0(this);
    }

    @Override // p159P8.InterfaceC1753i0
    /* JADX INFO: renamed from: f */
    public boolean getIsActive() {
        return true;
    }

    @Override // p209U8.LockFreeLinkedList3
    public String toString() {
        return DebugStrings.m9852a(this) + '@' + DebugStrings.m9853b(this) + "[job@" + DebugStrings.m9853b(m10028u()) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final C1777u0 m10028u() {
        C1777u0 c1777u0 = this.job;
        if (c1777u0 != null) {
            return c1777u0;
        }
        Intrinsics3.m34284x("job");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final void m10029v(C1777u0 c1777u0) {
        this.job = c1777u0;
    }
}
