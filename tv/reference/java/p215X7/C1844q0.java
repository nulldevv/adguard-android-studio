package p215X7;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.q0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, m19802d2 = {"LX7/q0;", "LX7/u0;", "LX7/u;", "LX7/n0;", "parent", "<init>", "(LX7/n0;)V", "", "F0", "()Z", "j", "Z", "M", "handlesException", "O", "onCancelComplete", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class C1844q0 extends C1852u0 implements CompletableJob {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean handlesException;

    public C1844q0(Job3 job3) {
        super(true);
        m8038X(job3);
        this.handlesException = m8000F0();
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m8000F0() {
        C1852u0 c1852u0M8017u;
        Job4 job4M8036Q = m8036Q();
        C1847s c1847s = job4M8036Q instanceof C1847s ? (C1847s) job4M8036Q : null;
        if (c1847s != null && (c1852u0M8017u = c1847s.m8017u()) != null) {
            while (!c1852u0M8017u.getHandlesException()) {
                Job4 job4M8036Q2 = c1852u0M8017u.m8036Q();
                C1847s c1847s2 = job4M8036Q2 instanceof C1847s ? (C1847s) job4M8036Q2 : null;
                if (c1847s2 == null || (c1852u0M8017u = c1847s2.m8017u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: M, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: O */
    public boolean mo8002O() {
        return true;
    }
}
