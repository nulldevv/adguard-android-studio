package io.sentry.android.core.internal.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.RequiresApi;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.ContextUtils2;
import io.sentry.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.u, reason: use source file name */
/* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryFrameMetricsCollector implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: u */
    public static final long f14753u = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: v */
    public static final long f14754v = TimeUnit.MILLISECONDS.toNanos(700);

    /* JADX INFO: renamed from: e */
    public final BuildInfoProvider f14755e;

    /* JADX INFO: renamed from: i */
    public final Set<Window> f14756i;

    /* JADX INFO: renamed from: j */
    public final ILogger f14757j;

    /* JADX INFO: renamed from: k */
    public Handler f14758k;

    /* JADX INFO: renamed from: l */
    public WeakReference<Window> f14759l;

    /* JADX INFO: renamed from: m */
    public final Map<String, b> f14760m;

    /* JADX INFO: renamed from: n */
    public boolean f14761n;

    /* JADX INFO: renamed from: o */
    public final c f14762o;

    /* JADX INFO: renamed from: p */
    public Window.OnFrameMetricsAvailableListener f14763p;

    /* JADX INFO: renamed from: q */
    public Choreographer f14764q;

    /* JADX INFO: renamed from: r */
    public Field f14765r;

    /* JADX INFO: renamed from: s */
    public long f14766s;

    /* JADX INFO: renamed from: t */
    public long f14767t;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.u$a */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public class a implements c {
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.u$b */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public interface b {
        /* JADX INFO: renamed from: d */
        void mo16528d(long j9, long j10, long j11, long j12, boolean z9, boolean z10, float f9);
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.u$c */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public interface c {
        @RequiresApi(api = 24)
        /* JADX INFO: renamed from: a */
        default void m16859a(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
            window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
        }

        @RequiresApi(api = 24)
        /* JADX INFO: renamed from: b */
        default void m16860b(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
            window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
        }
    }

    @SuppressLint({"NewApi"})
    public SentryFrameMetricsCollector(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this(context, iLogger, buildInfoProvider, new a());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m16846g(long j9) {
        return j9 > f14754v;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m16847h(long j9, long j10) {
        return j9 > j10;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m16848i(ILogger iLogger, Thread thread, Throwable th) {
        iLogger.mo15856b(SentryLevel.ERROR, "Error during frames measurements.", th);
    }

    @RequiresApi(api = 24)
    /* JADX INFO: renamed from: d */
    public final long m16849d(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public final long m16850e(FrameMetrics frameMetrics) {
        return this.f14755e.m16628d() >= 26 ? frameMetrics.getMetric(10) : m16851f();
    }

    /* JADX INFO: renamed from: f */
    public long m16851f() {
        Field field;
        Choreographer choreographer = this.f14764q;
        if (choreographer == null || (field = this.f14765r) == null) {
            return -1L;
        }
        try {
            Long l9 = (Long) field.get(choreographer);
            if (l9 != null) {
                return l9.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m16852j(ILogger iLogger) {
        try {
            this.f14764q = Choreographer.getInstance();
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m16853k(BuildInfoProvider buildInfoProvider, Window window, FrameMetrics frameMetrics, int i9) {
        long jNanoTime = System.nanoTime();
        float refreshRate = buildInfoProvider.m16628d() >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
        long j9 = f14753u;
        long jM16849d = m16849d(frameMetrics);
        long jMax = Math.max(0L, jM16849d - ((long) (j9 / refreshRate)));
        long jM16850e = m16850e(frameMetrics);
        if (jM16850e < 0) {
            jM16850e = jNanoTime - jM16849d;
        }
        long jMax2 = Math.max(jM16850e, this.f14767t);
        if (jMax2 == this.f14766s) {
            return;
        }
        this.f14766s = jMax2;
        this.f14767t = jMax2 + jM16849d;
        boolean zM16847h = m16847h(jM16849d, (long) (j9 / (refreshRate - 1.0f)));
        boolean z9 = zM16847h && m16846g(jM16849d);
        Iterator<b> it = this.f14760m.values().iterator();
        while (it.hasNext()) {
            it.next().mo16528d(jMax2, this.f14767t, jM16849d, jMax, zM16847h, z9, refreshRate);
            jM16849d = jM16849d;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m16854l(Window window) {
        WeakReference<Window> weakReference = this.f14759l;
        if (weakReference == null || weakReference.get() != window) {
            this.f14759l = new WeakReference<>(window);
            m16858p();
        }
    }

    /* JADX INFO: renamed from: m */
    public String m16855m(b bVar) {
        if (!this.f14761n) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        this.f14760m.put(string, bVar);
        m16858p();
        return string;
    }

    /* JADX INFO: renamed from: n */
    public void m16856n(String str) {
        if (this.f14761n) {
            if (str != null) {
                this.f14760m.remove(str);
            }
            WeakReference<Window> weakReference = this.f14759l;
            Window window = weakReference != null ? weakReference.get() : null;
            if (window == null || !this.f14760m.isEmpty()) {
                return;
            }
            m16857o(window);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: o */
    public final void m16857o(Window window) {
        if (this.f14756i.contains(window)) {
            if (this.f14755e.m16628d() >= 24) {
                try {
                    this.f14762o.m16860b(window, this.f14763p);
                } catch (Exception e9) {
                    this.f14757j.mo15856b(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", e9);
                }
            }
            this.f14756i.remove(window);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m16854l(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m16857o(activity.getWindow());
        WeakReference<Window> weakReference = this.f14759l;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.f14759l = null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: p */
    public final void m16858p() {
        WeakReference<Window> weakReference = this.f14759l;
        Window window = weakReference != null ? weakReference.get() : null;
        if (window == null || !this.f14761n || this.f14756i.contains(window) || this.f14760m.isEmpty() || this.f14755e.m16628d() < 24 || this.f14758k == null) {
            return;
        }
        this.f14756i.add(window);
        this.f14762o.m16859a(window, this.f14763p, this.f14758k);
    }

    @SuppressLint({"NewApi", "DiscouragedPrivateApi"})
    public SentryFrameMetricsCollector(Context context, final ILogger iLogger, final BuildInfoProvider buildInfoProvider, c cVar) {
        this.f14756i = new CopyOnWriteArraySet();
        this.f14760m = new ConcurrentHashMap();
        this.f14761n = false;
        this.f14766s = 0L;
        this.f14767t = 0L;
        Context context2 = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "The context is required");
        this.f14757j = (ILogger) Objects.m18574c(iLogger, "Logger is required");
        this.f14755e = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required");
        this.f14762o = (c) Objects.m18574c(cVar, "WindowFrameMetricsManager is required");
        if ((context2 instanceof Application) && buildInfoProvider.m16628d() >= 24) {
            this.f14761n = true;
            HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
            handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.r
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    SentryFrameMetricsCollector.m16848i(iLogger, thread, th);
                }
            });
            handlerThread.start();
            this.f14758k = new Handler(handlerThread.getLooper());
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14749e.m16852j(iLogger);
                }
            });
            try {
                Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                this.f14765r = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                iLogger.mo15856b(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e9);
            }
            this.f14763p = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.t
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i9) {
                    this.f14751a.m16853k(buildInfoProvider, window, frameMetrics, i9);
                }
            };
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
