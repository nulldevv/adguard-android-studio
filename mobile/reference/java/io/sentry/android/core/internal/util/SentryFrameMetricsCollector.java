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

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.t, reason: use source file name */
/* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryFrameMetricsCollector implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: u */
    public static final long f34605u = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: v */
    public static final long f34606v = TimeUnit.MILLISECONDS.toNanos(700);

    /* JADX INFO: renamed from: e */
    public final BuildInfoProvider f34607e;

    /* JADX INFO: renamed from: i */
    public final Set<Window> f34608i;

    /* JADX INFO: renamed from: j */
    public final ILogger f34609j;

    /* JADX INFO: renamed from: k */
    public Handler f34610k;

    /* JADX INFO: renamed from: l */
    public WeakReference<Window> f34611l;

    /* JADX INFO: renamed from: m */
    public final Map<String, b> f34612m;

    /* JADX INFO: renamed from: n */
    public boolean f34613n;

    /* JADX INFO: renamed from: o */
    public final c f34614o;

    /* JADX INFO: renamed from: p */
    public Window.OnFrameMetricsAvailableListener f34615p;

    /* JADX INFO: renamed from: q */
    public Choreographer f34616q;

    /* JADX INFO: renamed from: r */
    public Field f34617r;

    /* JADX INFO: renamed from: s */
    public long f34618s;

    /* JADX INFO: renamed from: t */
    public long f34619t;

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.t$a */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public class a implements c {
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.t$b */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public interface b {
        /* JADX INFO: renamed from: d */
        void mo30708d(long j10, long j11, long j12, long j13, boolean z9, boolean z10, float f10);
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.t$c */
    /* JADX INFO: compiled from: SentryFrameMetricsCollector.java */
    public interface c {
        @RequiresApi(api = 24)
        /* JADX INFO: renamed from: a */
        default void m31038a(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
            window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
        }

        @RequiresApi(api = 24)
        /* JADX INFO: renamed from: b */
        default void m31039b(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
            window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
        }
    }

    @SuppressLint({"NewApi"})
    public SentryFrameMetricsCollector(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this(context, iLogger, buildInfoProvider, new a());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m31025g(long j10) {
        return j10 > f34606v;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m31026h(long j10, long j11) {
        return j10 > j11;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m31027i(ILogger iLogger, Thread thread, Throwable th) {
        iLogger.mo30036b(SentryLevel.ERROR, "Error during frames measurements.", th);
    }

    @RequiresApi(api = 24)
    /* JADX INFO: renamed from: d */
    public final long m31028d(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public final long m31029e(FrameMetrics frameMetrics) {
        return this.f34607e.m30808d() >= 26 ? frameMetrics.getMetric(10) : m31030f();
    }

    /* JADX INFO: renamed from: f */
    public long m31030f() {
        Field field;
        Choreographer choreographer = this.f34616q;
        if (choreographer == null || (field = this.f34617r) == null) {
            return -1L;
        }
        try {
            Long l10 = (Long) field.get(choreographer);
            if (l10 != null) {
                return l10.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m31031j(ILogger iLogger) {
        try {
            this.f34616q = Choreographer.getInstance();
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m31032k(BuildInfoProvider buildInfoProvider, Window window, FrameMetrics frameMetrics, int i10) {
        long jNanoTime = System.nanoTime();
        float refreshRate = buildInfoProvider.m30808d() >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
        long j10 = f34605u;
        long jM31028d = m31028d(frameMetrics);
        long jMax = Math.max(0L, jM31028d - ((long) (j10 / refreshRate)));
        long jM31029e = m31029e(frameMetrics);
        if (jM31029e < 0) {
            jM31029e = jNanoTime - jM31028d;
        }
        long jMax2 = Math.max(jM31029e, this.f34619t);
        if (jMax2 == this.f34618s) {
            return;
        }
        this.f34618s = jMax2;
        this.f34619t = jMax2 + jM31028d;
        boolean zM31026h = m31026h(jM31028d, (long) (j10 / (refreshRate - 1.0f)));
        boolean z9 = zM31026h && m31025g(jM31028d);
        Iterator<b> it = this.f34612m.values().iterator();
        while (it.hasNext()) {
            it.next().mo30708d(jMax2, this.f34619t, jM31028d, jMax, zM31026h, z9, refreshRate);
            jM31028d = jM31028d;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m31033l(Window window) {
        WeakReference<Window> weakReference = this.f34611l;
        if (weakReference == null || weakReference.get() != window) {
            this.f34611l = new WeakReference<>(window);
            m31037p();
        }
    }

    /* JADX INFO: renamed from: m */
    public String m31034m(b bVar) {
        if (!this.f34613n) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        this.f34612m.put(string, bVar);
        m31037p();
        return string;
    }

    /* JADX INFO: renamed from: n */
    public void m31035n(String str) {
        if (this.f34613n) {
            if (str != null) {
                this.f34612m.remove(str);
            }
            WeakReference<Window> weakReference = this.f34611l;
            Window window = weakReference != null ? weakReference.get() : null;
            if (window == null || !this.f34612m.isEmpty()) {
                return;
            }
            m31036o(window);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: o */
    public final void m31036o(Window window) {
        if (this.f34608i.contains(window)) {
            if (this.f34607e.m30808d() >= 24) {
                try {
                    this.f34614o.m31039b(window, this.f34615p);
                } catch (Exception e10) {
                    this.f34609j.mo30036b(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", e10);
                }
            }
            this.f34608i.remove(window);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m31033l(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m31036o(activity.getWindow());
        WeakReference<Window> weakReference = this.f34611l;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.f34611l = null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: p */
    public final void m31037p() {
        WeakReference<Window> weakReference = this.f34611l;
        Window window = weakReference != null ? weakReference.get() : null;
        if (window == null || !this.f34613n || this.f34608i.contains(window) || this.f34612m.isEmpty() || this.f34607e.m30808d() < 24 || this.f34610k == null) {
            return;
        }
        this.f34608i.add(window);
        this.f34614o.m31038a(window, this.f34615p, this.f34610k);
    }

    @SuppressLint({"NewApi", "DiscouragedPrivateApi"})
    public SentryFrameMetricsCollector(Context context, final ILogger iLogger, final BuildInfoProvider buildInfoProvider, c cVar) {
        this.f34608i = new CopyOnWriteArraySet();
        this.f34612m = new ConcurrentHashMap();
        this.f34613n = false;
        this.f34618s = 0L;
        this.f34619t = 0L;
        Context context2 = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "The context is required");
        this.f34609j = (ILogger) Objects.m32754c(iLogger, "Logger is required");
        this.f34607e = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required");
        this.f34614o = (c) Objects.m32754c(cVar, "WindowFrameMetricsManager is required");
        if ((context2 instanceof Application) && buildInfoProvider.m30808d() >= 24) {
            this.f34613n = true;
            HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
            handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.q
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    SentryFrameMetricsCollector.m31027i(iLogger, thread, th);
                }
            });
            handlerThread.start();
            this.f34610k = new Handler(handlerThread.getLooper());
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.internal.util.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34601e.m31031j(iLogger);
                }
            });
            try {
                Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                this.f34617r = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                iLogger.mo30036b(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e10);
            }
            this.f34615p = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.s
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                    this.f34603a.m31032k(buildInfoProvider, window, frameMetrics, i10);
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
