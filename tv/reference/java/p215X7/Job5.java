package p215X7;

import java.util.concurrent.CancellationException;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.s0, reason: use source file name */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\n\u001a\u00020\t*\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\t*\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"LX7/n0;", "parent", "LX7/u;", "a", "(LX7/n0;)LX7/u;", "Lr6/g;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Lm6/E;", "c", "(Lr6/g;Ljava/util/concurrent/CancellationException;)V", "e", "(LX7/n0;)V", "f", "(Lr6/g;)V", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class Job5 {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m8010a(Job3 job3) {
        return new C1844q0(job3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletableJob m8011b(Job3 job3, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            job3 = null;
        }
        return C1846r0.m8004a(job3);
    }

    /* JADX INFO: renamed from: c */
    public static final void m8012c(CoroutineContext4 coroutineContext4, CancellationException cancellationException) {
        Job3 job3 = (Job3) coroutineContext4.get(Job3.INSTANCE);
        if (job3 != null) {
            job3.mo7987i(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8013d(CoroutineContext4 coroutineContext4, CancellationException cancellationException, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            cancellationException = null;
        }
        C1846r0.m8006c(coroutineContext4, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final void m8014e(Job3 job3) {
        if (!job3.mo7918f()) {
            throw job3.mo7985B();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m8015f(CoroutineContext4 coroutineContext4) {
        Job3 job3 = (Job3) coroutineContext4.get(Job3.INSTANCE);
        if (job3 != null) {
            C1846r0.m8008e(job3);
        }
    }
}
