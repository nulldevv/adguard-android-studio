package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.ref.WeakReference;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m3.q */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"", "throwable", "", "executorName", "Le7/E;", "c", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "Lm3/P;", "executor", "", "delayMillis", "Lkotlin/Function0;", "block", "Lm3/H;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/ScheduledThreadPoolExecutor;Lm3/P;JLt7/a;)Lm3/H;", "concurrency_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C9597q {

    /* JADX INFO: renamed from: m3.q$a */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AtomicReference<InterfaceC10177a<Unit>> f37332e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AtomicReference<InterfaceC10177a<Unit>> atomicReference) {
            super(0);
            this.f37332e = atomicReference;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC10177a<Unit> andSet = this.f37332e.getAndSet(null);
            if (andSet != null) {
                andSet.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m35042c(Throwable throwable, String executorName) {
        Intrinsics3.m34267g(throwable, "throwable");
        Intrinsics3.m34267g(executorName, "executorName");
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
    public static final ScheduledWork m35043d(ScheduledThreadPoolExecutor timer, final WorkExecutor executor, long j10, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(timer, "timer");
        Intrinsics3.m34267g(executor, "executor");
        Intrinsics3.m34267g(block, "block");
        final AtomicReference atomicReference = new AtomicReference(block);
        final ScheduledFuture<?> scheduledFutureSchedule = timer.schedule(new Runnable() { // from class: m3.o
            @Override // java.lang.Runnable
            public final void run() {
                C9597q.m35044e(atomicReference, executor);
            }
        }, j10, TimeUnit.MILLISECONDS);
        final WeakReference weakReference = new WeakReference(atomicReference);
        return new ScheduledWork() { // from class: m3.p
            @Override // p407m3.ScheduledWork
            public final void cancel() {
                C9597q.m35045f(weakReference, scheduledFutureSchedule);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static final void m35044e(AtomicReference pendingBlock, WorkExecutor executor) {
        Intrinsics3.m34267g(pendingBlock, "$pendingBlock");
        Intrinsics3.m34267g(executor, "$executor");
        if (pendingBlock.get() != null) {
            try {
                executor.mo34931d(new a(pendingBlock));
            } catch (RejectedExecutionException unused) {
                pendingBlock.set(null);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m35045f(WeakReference handle, ScheduledFuture scheduledFuture) {
        Intrinsics3.m34267g(handle, "$handle");
        AtomicReference atomicReference = (AtomicReference) handle.get();
        if (atomicReference != null) {
            atomicReference.set(null);
        }
        scheduledFuture.cancel(false);
    }
}
