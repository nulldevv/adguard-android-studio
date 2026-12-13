package p159P8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import p209U8.Concurrent;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.e0, reason: use source file name */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"LP8/e0;", "LP8/d0;", "LP8/N;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "close", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/util/concurrent/RejectedExecutionException;", "exception", "N", "(Lj7/g;Ljava/util/concurrent/RejectedExecutionException;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/Executor;", "E0", "()Ljava/util/concurrent/Executor;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Executors3 extends Executors2 implements Delay {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Executor executor;

    public Executors3(Executor executor) {
        this.executor = executor;
        Concurrent.m11937a(getExecutor());
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public Executor getExecutor() {
        return this.executor;
    }

    /* JADX INFO: renamed from: N */
    public final void m9949N(CoroutineContext4 context, RejectedExecutionException exception) {
        C1771r0.m10017c(context, C1741c0.m9944a("The task was rejected", exception));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        Runnable runnableM9940h;
        try {
            Executor executor = getExecutor();
            AbstractTimeSource abstractTimeSourceM9943a = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a == null || (runnableM9940h = abstractTimeSourceM9943a.m9940h(block)) == null) {
                runnableM9940h = block;
            }
            executor.execute(runnableM9940h);
        } catch (RejectedExecutionException e10) {
            AbstractTimeSource abstractTimeSourceM9943a2 = AbstractTimeSource2.m9943a();
            if (abstractTimeSourceM9943a2 != null) {
                abstractTimeSourceM9943a2.m9937e();
            }
            m9949N(context, e10);
            Dispatchers.m9887b().dispatch(context, block);
        }
    }

    public boolean equals(Object other) {
        return (other instanceof Executors3) && ((Executors3) other).getExecutor() == getExecutor();
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // p159P8.CoroutineDispatcher
    public String toString() {
        return getExecutor().toString();
    }
}
