package p159P8;

import java.util.concurrent.CancellationException;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.s0, reason: use source file name */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\n\u001a\u00020\t*\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\t*\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LP8/n0;", "parent", "LP8/u;", "a", "(LP8/n0;)LP8/u;", "Lj7/g;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Le7/E;", "c", "(Lj7/g;Ljava/util/concurrent/CancellationException;)V", "e", "(LP8/n0;)V", "f", "(Lj7/g;)V", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class Job5 {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m10021a(Job3 job3) {
        return new C1769q0(job3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableJob m10022b(Job3 job3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            job3 = null;
        }
        return C1771r0.m10015a(job3);
    }

    /* JADX INFO: renamed from: c */
    public static final void m10023c(CoroutineContext4 coroutineContext4, CancellationException cancellationException) {
        Job3 job3 = (Job3) coroutineContext4.get(Job3.INSTANCE);
        if (job3 != null) {
            job3.mo9998i(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m10024d(CoroutineContext4 coroutineContext4, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        C1771r0.m10017c(coroutineContext4, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final void m10025e(Job3 job3) {
        if (!job3.mo9929f()) {
            throw job3.mo9996D();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m10026f(CoroutineContext4 coroutineContext4) {
        Job3 job3 = (Job3) coroutineContext4.get(Job3.INSTANCE);
        if (job3 != null) {
            C1771r0.m10019e(job3);
        }
    }
}
