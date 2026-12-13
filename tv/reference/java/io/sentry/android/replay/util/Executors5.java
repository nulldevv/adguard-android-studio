package io.sentry.android.replay.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.g, reason: use source file name */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"Ljava/util/concurrent/ExecutorService;", "Lio/sentry/q2;", "options", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/ExecutorService;Lio/sentry/q2;)V", "Lio/sentry/Y;", "", "taskName", "Ljava/lang/Runnable;", "task", "Ljava/util/concurrent/Future;", "g", "(Lio/sentry/Y;Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", "h", "(Ljava/util/concurrent/ExecutorService;Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/ScheduledExecutorService;", "", "initialDelay", TypedValues.Cycle.S_WAVE_PERIOD, "Ljava/util/concurrent/TimeUnit;", "unit", "Ljava/util/concurrent/ScheduledFuture;", "e", "(Ljava/util/concurrent/ScheduledExecutorService;Lio/sentry/q2;Ljava/lang/String;JJLjava/util/concurrent/TimeUnit;Ljava/lang/Runnable;)Ljava/util/concurrent/ScheduledFuture;", "sentry-android-replay_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Executors5 {
    /* JADX INFO: renamed from: d */
    public static final void m17240d(ExecutorService executorService, SentryOptions options) {
        Intrinsics.m19859f(executorService, "<this>");
        Intrinsics.m19859f(options, "options");
        synchronized (executorService) {
            if (!executorService.isShutdown()) {
                executorService.shutdown();
            }
            try {
                if (!executorService.awaitTermination(options.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final ScheduledFuture<?> m17241e(ScheduledExecutorService scheduledExecutorService, final SentryOptions options, final String taskName, long j9, long j10, TimeUnit unit, final Runnable task) {
        Intrinsics.m19859f(scheduledExecutorService, "<this>");
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(taskName, "taskName");
        Intrinsics.m19859f(unit, "unit");
        Intrinsics.m19859f(task, "task");
        try {
            return scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: io.sentry.android.replay.util.e
                @Override // java.lang.Runnable
                public final void run() {
                    Executors5.m17242f(task, options, taskName);
                }
            }, j9, j10, unit);
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to submit task " + taskName + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m17242f(Runnable task, SentryOptions options, String taskName) {
        Intrinsics.m19859f(task, "$task");
        Intrinsics.m19859f(options, "$options");
        Intrinsics.m19859f(taskName, "$taskName");
        try {
            task.run();
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to execute task " + taskName, th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Future<?> m17243g(ISentryExecutorService iSentryExecutorService, final SentryOptions options, final String taskName, final Runnable task) {
        Intrinsics.m19859f(iSentryExecutorService, "<this>");
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(taskName, "taskName");
        Intrinsics.m19859f(task, "task");
        try {
            return iSentryExecutorService.submit(new Runnable() { // from class: io.sentry.android.replay.util.f
                @Override // java.lang.Runnable
                public final void run() {
                    Executors5.m17245i(task, options, taskName);
                }
            });
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to submit task " + taskName + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final Future<?> m17244h(ExecutorService executorService, final SentryOptions options, final String taskName, final Runnable task) {
        Intrinsics.m19859f(executorService, "<this>");
        Intrinsics.m19859f(options, "options");
        Intrinsics.m19859f(taskName, "taskName");
        Intrinsics.m19859f(task, "task");
        try {
            return executorService.submit(new Runnable() { // from class: io.sentry.android.replay.util.d
                @Override // java.lang.Runnable
                public final void run() {
                    Executors5.m17246j(task, options, taskName);
                }
            });
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to submit task " + taskName + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m17245i(Runnable task, SentryOptions options, String taskName) {
        Intrinsics.m19859f(task, "$task");
        Intrinsics.m19859f(options, "$options");
        Intrinsics.m19859f(taskName, "$taskName");
        try {
            task.run();
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to execute task " + taskName, th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m17246j(Runnable task, SentryOptions options, String taskName) {
        Intrinsics.m19859f(task, "$task");
        Intrinsics.m19859f(options, "$options");
        Intrinsics.m19859f(taskName, "$taskName");
        try {
            task.run();
        } catch (Throwable th) {
            options.getLogger().mo15856b(SentryLevel.ERROR, "Failed to execute task " + taskName, th);
        }
    }
}
