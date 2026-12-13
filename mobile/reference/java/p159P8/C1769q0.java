package p159P8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.q0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, m34209d2 = {"LP8/q0;", "LP8/u0;", "LP8/u;", "LP8/n0;", "parent", "<init>", "(LP8/n0;)V", "", "F0", "()Z", "j", "Z", "M", "handlesException", "O", "onCancelComplete", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class C1769q0 extends C1777u0 implements CompletableJob {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean handlesException;

    public C1769q0(Job3 job3) {
        super(true);
        m10049V(job3);
        this.handlesException = m10011F0();
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m10011F0() {
        C1777u0 c1777u0M10028u;
        Job4 job4M10047Q = m10047Q();
        C1772s c1772s = job4M10047Q instanceof C1772s ? (C1772s) job4M10047Q : null;
        if (c1772s != null && (c1777u0M10028u = c1772s.m10028u()) != null) {
            while (!c1777u0M10028u.getHandlesException()) {
                Job4 job4M10047Q2 = c1777u0M10028u.m10047Q();
                C1772s c1772s2 = job4M10047Q2 instanceof C1772s ? (C1772s) job4M10047Q2 : null;
                if (c1772s2 == null || (c1777u0M10028u = c1772s2.m10028u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: M, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: O */
    public boolean mo10013O() {
        return true;
    }
}
