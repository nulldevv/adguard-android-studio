package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.ref.WeakReference;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p2.p */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"", "throwable", "", "executorName", "Lm6/E;", "c", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "Lp2/O;", "executor", "", "delayMillis", "Lkotlin/Function0;", "block", "Lp2/G;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/ScheduledThreadPoolExecutor;Lp2/O;JLB6/a;)Lp2/G;", "concurrency_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C6875p {

    /* JADX INFO: renamed from: p2.p$a */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AtomicReference<InterfaceC0107a<Unit>> f19397e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AtomicReference<InterfaceC0107a<Unit>> atomicReference) {
            super(0);
            this.f19397e = atomicReference;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC0107a<Unit> andSet = this.f19397e.getAndSet(null);
            if (andSet != null) {
                andSet.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m23059c(Throwable throwable, String executorName) {
        Intrinsics.m19859f(throwable, "throwable");
        Intrinsics.m19859f(executorName, "executorName");
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(threadCurrentThread, throwable);
            return;
        }
        System.err.println("Uncaught exception in executor '" + executorName + "' on thread " + threadCurrentThread.getName());
        throwable.printStackTrace();
    }

    /* JADX INFO: renamed from: d */
    public static final ScheduledWork m23060d(ScheduledThreadPoolExecutor timer, final WorkExecutor executor, long j9, InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(timer, "timer");
        Intrinsics.m19859f(executor, "executor");
        Intrinsics.m19859f(block, "block");
        final AtomicReference atomicReference = new AtomicReference(block);
        final ScheduledFuture<?> scheduledFutureSchedule = timer.schedule(new Runnable() { // from class: p2.n
            @Override // java.lang.Runnable
            public final void run() {
                C6875p.m23061e(atomicReference, executor);
            }
        }, j9, TimeUnit.MILLISECONDS);
        final WeakReference weakReference = new WeakReference(atomicReference);
        return new ScheduledWork() { // from class: p2.o
            @Override // p402p2.ScheduledWork
            public final void cancel() {
                C6875p.m23062f(weakReference, scheduledFutureSchedule);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static final void m23061e(AtomicReference pendingBlock, WorkExecutor executor) {
        Intrinsics.m19859f(pendingBlock, "$pendingBlock");
        Intrinsics.m19859f(executor, "$executor");
        if (pendingBlock.get() != null) {
            try {
                executor.mo22949a(new a(pendingBlock));
            } catch (RejectedExecutionException unused) {
                pendingBlock.set(null);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m23062f(WeakReference handle, ScheduledFuture scheduledFuture) {
        Intrinsics.m19859f(handle, "$handle");
        AtomicReference atomicReference = (AtomicReference) handle.get();
        if (atomicReference != null) {
            atomicReference.set(null);
        }
        scheduledFuture.cancel(false);
    }
}
