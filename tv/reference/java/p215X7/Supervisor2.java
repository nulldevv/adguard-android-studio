package p215X7;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.F0, reason: use source file name */
/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"LX7/n0;", "parent", "LX7/u;", "a", "(LX7/n0;)LX7/u;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Supervisor2 {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m7828a(Job3 job3) {
        return new Supervisor(job3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableJob m7829b(Job3 job3, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            job3 = null;
        }
        return m7828a(job3);
    }
}
