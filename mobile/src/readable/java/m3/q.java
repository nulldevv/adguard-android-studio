package m3;

import java.io.PrintStream;
import java.lang.Thread.UncaughtExceptionHandler;
import java.lang.ref.WeakReference;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.p;
import t7.a;

/** DefaultThreading.android.kt */
@kotlin.Metadata(
    d1 = {"\u00004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0000\u00a2\u0006\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"},
    d2 = {"", "throwable", "", "executorName", "Le7/E;", "c", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "Lm3/P;", "executor", "", "delayMillis", "Lkotlin/Function0;", "block", "Lm3/H;", "d", "(Ljava/util/concurrent/ScheduledThreadPoolExecutor;Lm3/P;JLt7/a;)Lm3/H;", "concurrency_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class q {
    private q() {}

    public static void a(WeakReference weakReference, ScheduledFuture scheduledFuture) {
        f(weakReference, scheduledFuture);
    }

    public static void b(AtomicReference atomicReference, P value) {
        e(atomicReference, value);
    }

    public static final void c(Throwable throwable, String executorName) {
        p.g(throwable, "throwable");
        p.g(executorName, "executorName");
        Thread thread = Thread.currentThread();
        UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(thread, throwable);
        } else {
            PrintStream printStream = System.err;
            String name = thread.getName();
            StringBuilder builder = new StringBuilder();
            builder.append("Uncaught exception in executor '");
            builder.append(executorName);
            builder.append("' on thread ");
            builder.append(name);
            printStream.println(builder.toString());
            throwable.printStackTrace();
        }
    }

    public static final H d(ScheduledThreadPoolExecutor timer, P executor, long delayMillis, a block) {
        p.g(timer, "timer");
        p.g(executor, "executor");
        p.g(block, "block");
        AtomicReference atomicReference = new AtomicReference(block);
        ScheduledFuture scheduledFuture = timer.schedule(new o(atomicReference, executor), delayMillis, TimeUnit.MILLISECONDS);
        return new m3.p(new WeakReference(atomicReference), scheduledFuture);
    }

    public static final void e(AtomicReference atomicReference, P value) {
        p.g(atomicReference, "$pendingBlock");
        p.g(value, "$executor");
        if (atomicReference.get() != null) {
            try {
                m3.q$a value2 = new m3.q$a(atomicReference);
                value.d(value2);
            } catch (RejectedExecutionException rejectedExecutionException) {
                atomicReference.set(null);
            }
        }
    }

    public static final void f(WeakReference weakReference, ScheduledFuture scheduledFuture) {
        p.g(weakReference, "$handle");
        AtomicReference atomicReference = (AtomicReference)weakReference.get();
        if (atomicReference != null) {
            atomicReference.set(null);
        }

        scheduledFuture.cancel(false);
    }
}
