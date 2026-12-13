package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.DateUtils2;
import io.sentry.HubAdapter;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.ITransaction;
import io.sentry.ITransactionProfiler;
import io.sentry.PerformanceCollectionData;
import io.sentry.ProfilingTraceData;
import io.sentry.ProfilingTransactionData;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.CpuInfoUtils;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.D, reason: use source file name */
/* JADX INFO: compiled from: AndroidTransactionProfiler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidTransactionProfiler implements ITransactionProfiler {

    /* JADX INFO: renamed from: a */
    public final Context f34304a;

    /* JADX INFO: renamed from: b */
    public final ILogger f34305b;

    /* JADX INFO: renamed from: c */
    public final String f34306c;

    /* JADX INFO: renamed from: d */
    public final boolean f34307d;

    /* JADX INFO: renamed from: e */
    public final int f34308e;

    /* JADX INFO: renamed from: f */
    public final ISentryExecutorService f34309f;

    /* JADX INFO: renamed from: g */
    public final BuildInfoProvider f34310g;

    /* JADX INFO: renamed from: h */
    public boolean f34311h;

    /* JADX INFO: renamed from: i */
    public int f34312i;

    /* JADX INFO: renamed from: j */
    public final SentryFrameMetricsCollector f34313j;

    /* JADX INFO: renamed from: k */
    public ProfilingTransactionData f34314k;

    /* JADX INFO: renamed from: l */
    public AndroidProfiler f34315l;

    /* JADX INFO: renamed from: m */
    public long f34316m;

    /* JADX INFO: renamed from: n */
    public long f34317n;

    /* JADX INFO: renamed from: o */
    public Date f34318o;

    public AndroidTransactionProfiler(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this(context, buildInfoProvider, sentryFrameMetricsCollector, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m30712f() {
        return CpuInfoUtils.m30998a().m31000c();
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: a */
    public synchronized ProfilingTraceData mo30228a(ITransaction iTransaction, List<PerformanceCollectionData> list, SentryOptions sentryOptions) {
        return m30716h(iTransaction.getName(), iTransaction.mo30127n().toString(), iTransaction.mo30130q().m30266k().toString(), false, list, sentryOptions);
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: b */
    public synchronized void mo30229b(ITransaction iTransaction) {
        if (this.f34312i > 0 && this.f34314k == null) {
            this.f34314k = new ProfilingTransactionData(iTransaction, Long.valueOf(this.f34316m), Long.valueOf(this.f34317n));
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public void close() {
        ProfilingTransactionData profilingTransactionData = this.f34314k;
        if (profilingTransactionData != null) {
            m30716h(profilingTransactionData.m30473i(), this.f34314k.m30472h(), this.f34314k.m30474j(), true, null, HubAdapter.m30226a().mo30216v());
        } else {
            int i10 = this.f34312i;
            if (i10 != 0) {
                this.f34312i = i10 - 1;
            }
        }
        AndroidProfiler androidProfiler = this.f34315l;
        if (androidProfiler != null) {
            androidProfiler.m30703f();
        }
    }

    /* JADX INFO: renamed from: d */
    public final ActivityManager.MemoryInfo m30713d() {
        try {
            ActivityManager activityManager = (ActivityManager) this.f34304a.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            this.f34305b.mo30037c(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            this.f34305b.mo30036b(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30714e() {
        if (this.f34311h) {
            return;
        }
        this.f34311h = true;
        if (!this.f34307d) {
            this.f34305b.mo30037c(SentryLevel.INFO, "Profiling is disabled in options.", new Object[0]);
            return;
        }
        String str = this.f34306c;
        if (str == null) {
            this.f34305b.mo30037c(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            return;
        }
        int i10 = this.f34308e;
        if (i10 <= 0) {
            this.f34305b.mo30037c(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i10));
        } else {
            this.f34315l = new AndroidProfiler(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f34308e, this.f34313j, this.f34309f, this.f34305b, this.f34310g);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public final boolean m30715g() {
        AndroidProfiler.c cVarM30707j;
        AndroidProfiler androidProfiler = this.f34315l;
        if (androidProfiler == null || (cVarM30707j = androidProfiler.m30707j()) == null) {
            return false;
        }
        this.f34316m = cVarM30707j.f34293a;
        this.f34317n = cVarM30707j.f34294b;
        this.f34318o = cVarM30707j.f34295c;
        return true;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: h */
    public final synchronized ProfilingTraceData m30716h(String str, String str2, String str3, boolean z9, List<PerformanceCollectionData> list, SentryOptions sentryOptions) {
        try {
            if (this.f34315l == null) {
                return null;
            }
            if (this.f34310g.m30808d() < 22) {
                return null;
            }
            ProfilingTransactionData profilingTransactionData = this.f34314k;
            if (profilingTransactionData != null && profilingTransactionData.m30472h().equals(str2)) {
                int i10 = this.f34312i;
                if (i10 > 0) {
                    this.f34312i = i10 - 1;
                }
                this.f34305b.mo30037c(SentryLevel.DEBUG, "Transaction %s (%s) finished.", str, str3);
                if (this.f34312i != 0) {
                    ProfilingTransactionData profilingTransactionData2 = this.f34314k;
                    if (profilingTransactionData2 != null) {
                        profilingTransactionData2.m30475k(Long.valueOf(SystemClock.elapsedRealtimeNanos()), Long.valueOf(this.f34316m), Long.valueOf(Process.getElapsedCpuTime()), Long.valueOf(this.f34317n));
                    }
                    return null;
                }
                AndroidProfiler.b bVarM30704g = this.f34315l.m30704g(false, list);
                if (bVarM30704g == null) {
                    return null;
                }
                long j10 = bVarM30704g.f34288a - this.f34316m;
                ArrayList arrayList = new ArrayList(1);
                ProfilingTransactionData profilingTransactionData3 = this.f34314k;
                if (profilingTransactionData3 != null) {
                    arrayList.add(profilingTransactionData3);
                }
                this.f34314k = null;
                this.f34312i = 0;
                ActivityManager.MemoryInfo memoryInfoM30713d = m30713d();
                String string = memoryInfoM30713d != null ? Long.toString(memoryInfoM30713d.totalMem) : "0";
                String[] strArr = Build.SUPPORTED_ABIS;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ProfilingTransactionData) it.next()).m30475k(Long.valueOf(bVarM30704g.f34288a), Long.valueOf(this.f34316m), Long.valueOf(bVarM30704g.f34289b), Long.valueOf(this.f34317n));
                    arrayList = arrayList;
                }
                return new ProfilingTraceData(bVarM30704g.f34290c, this.f34318o, arrayList, str, str2, str3, Long.toString(j10), this.f34310g.m30808d(), (strArr == null || strArr.length <= 0) ? "" : strArr[0], new Callable() { // from class: io.sentry.android.core.C
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return AndroidTransactionProfiler.m30712f();
                    }
                }, this.f34310g.m30806b(), this.f34310g.m30807c(), this.f34310g.m30809e(), this.f34310g.m30810f(), string, sentryOptions.getProguardUuid(), sentryOptions.getRelease(), sentryOptions.getEnvironment(), (bVarM30704g.f34292e || z9) ? "timeout" : "normal", bVarM30704g.f34291d);
            }
            this.f34305b.mo30037c(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public boolean isRunning() {
        return this.f34312i != 0;
    }

    @Override // io.sentry.ITransactionProfiler
    public synchronized void start() {
        try {
            if (this.f34310g.m30808d() < 22) {
                return;
            }
            m30714e();
            int i10 = this.f34312i + 1;
            this.f34312i = i10;
            if (i10 == 1 && m30715g()) {
                this.f34305b.mo30037c(SentryLevel.DEBUG, "Profiler started.", new Object[0]);
            } else {
                this.f34312i--;
                this.f34305b.mo30037c(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public AndroidTransactionProfiler(Context context, BuildInfoProvider buildInfoProvider, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, boolean z9, int i10, ISentryExecutorService iSentryExecutorService) {
        this.f34311h = false;
        this.f34312i = 0;
        this.f34315l = null;
        this.f34304a = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "The application context is required");
        this.f34305b = (ILogger) Objects.m32754c(iLogger, "ILogger is required");
        this.f34313j = (SentryFrameMetricsCollector) Objects.m32754c(sentryFrameMetricsCollector, "SentryFrameMetricsCollector is required");
        this.f34310g = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "The BuildInfoProvider is required.");
        this.f34306c = str;
        this.f34307d = z9;
        this.f34308e = i10;
        this.f34309f = (ISentryExecutorService) Objects.m32754c(iSentryExecutorService, "The ISentryExecutorService is required.");
        this.f34318o = DateUtils2.m31811c();
    }
}
