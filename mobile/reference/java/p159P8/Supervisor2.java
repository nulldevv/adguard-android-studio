package p159P8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.F0, reason: use source file name */
/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LP8/n0;", "parent", "LP8/u;", "a", "(LP8/n0;)LP8/u;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Supervisor2 {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m9839a(Job3 job3) {
        return new Supervisor(job3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableJob m9840b(Job3 job3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            job3 = null;
        }
        return m9839a(job3);
    }
}
