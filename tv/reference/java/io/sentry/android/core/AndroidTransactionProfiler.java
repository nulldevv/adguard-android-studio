package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidTransactionProfiler implements ITransactionProfiler {

    /* JADX INFO: renamed from: a */
    public final Context f14452a;

    /* JADX INFO: renamed from: b */
    public final ILogger f14453b;

    /* JADX INFO: renamed from: c */
    public final String f14454c;

    /* JADX INFO: renamed from: d */
    public final boolean f14455d;

    /* JADX INFO: renamed from: e */
    public final int f14456e;

    /* JADX INFO: renamed from: f */
    public final ISentryExecutorService f14457f;

    /* JADX INFO: renamed from: g */
    public final BuildInfoProvider f14458g;

    /* JADX INFO: renamed from: h */
    public boolean f14459h;

    /* JADX INFO: renamed from: i */
    public int f14460i;

    /* JADX INFO: renamed from: j */
    public final SentryFrameMetricsCollector f14461j;

    /* JADX INFO: renamed from: k */
    public ProfilingTransactionData f14462k;

    /* JADX INFO: renamed from: l */
    public AndroidProfiler f14463l;

    /* JADX INFO: renamed from: m */
    public long f14464m;

    /* JADX INFO: renamed from: n */
    public long f14465n;

    /* JADX INFO: renamed from: o */
    public Date f14466o;

    public AndroidTransactionProfiler(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this(context, buildInfoProvider, sentryFrameMetricsCollector, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ List m16532f() {
        return CpuInfoUtils.m16818a().m16820c();
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: a */
    public synchronized ProfilingTraceData mo16048a(ITransaction iTransaction, List<PerformanceCollectionData> list, SentryOptions sentryOptions) {
        return m16536h(iTransaction.getName(), iTransaction.mo15947n().toString(), iTransaction.mo15950q().m16086k().toString(), false, list, sentryOptions);
    }

    @Override // io.sentry.ITransactionProfiler
    /* JADX INFO: renamed from: b */
    public synchronized void mo16049b(ITransaction iTransaction) {
        if (this.f14460i > 0 && this.f14462k == null) {
            this.f14462k = new ProfilingTransactionData(iTransaction, Long.valueOf(this.f14464m), Long.valueOf(this.f14465n));
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public void close() {
        ProfilingTransactionData profilingTransactionData = this.f14462k;
        if (profilingTransactionData != null) {
            m16536h(profilingTransactionData.m16293i(), this.f14462k.m16292h(), this.f14462k.m16294j(), true, null, HubAdapter.m16046a().mo16036v());
        } else {
            int i9 = this.f14460i;
            if (i9 != 0) {
                this.f14460i = i9 - 1;
            }
        }
        AndroidProfiler androidProfiler = this.f14463l;
        if (androidProfiler != null) {
            androidProfiler.m16523f();
        }
    }

    /* JADX INFO: renamed from: d */
    public final ActivityManager.MemoryInfo m16533d() {
        try {
            ActivityManager activityManager = (ActivityManager) this.f14452a.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            this.f14453b.mo15857c(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            this.f14453b.mo15856b(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m16534e() {
        if (this.f14459h) {
            return;
        }
        this.f14459h = true;
        if (!this.f14455d) {
            this.f14453b.mo15857c(SentryLevel.INFO, "Profiling is disabled in options.", new Object[0]);
            return;
        }
        String str = this.f14454c;
        if (str == null) {
            this.f14453b.mo15857c(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            return;
        }
        int i9 = this.f14456e;
        if (i9 <= 0) {
            this.f14453b.mo15857c(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i9));
        } else {
            this.f14463l = new AndroidProfiler(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f14456e, this.f14461j, this.f14457f, this.f14453b, this.f14458g);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public final boolean m16535g() {
        AndroidProfiler.c cVarM16527j;
        AndroidProfiler androidProfiler = this.f14463l;
        if (androidProfiler == null || (cVarM16527j = androidProfiler.m16527j()) == null) {
            return false;
        }
        this.f14464m = cVarM16527j.f14441a;
        this.f14465n = cVarM16527j.f14442b;
        this.f14466o = cVarM16527j.f14443c;
        return true;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: h */
    public final synchronized ProfilingTraceData m16536h(String str, String str2, String str3, boolean z9, List<PerformanceCollectionData> list, SentryOptions sentryOptions) {
        try {
            if (this.f14463l == null) {
                return null;
            }
            if (this.f14458g.m16628d() < 22) {
                return null;
            }
            ProfilingTransactionData profilingTransactionData = this.f14462k;
            if (profilingTransactionData != null && profilingTransactionData.m16292h().equals(str2)) {
                int i9 = this.f14460i;
                if (i9 > 0) {
                    this.f14460i = i9 - 1;
                }
                this.f14453b.mo15857c(SentryLevel.DEBUG, "Transaction %s (%s) finished.", str, str3);
                if (this.f14460i != 0) {
                    ProfilingTransactionData profilingTransactionData2 = this.f14462k;
                    if (profilingTransactionData2 != null) {
                        profilingTransactionData2.m16295k(Long.valueOf(SystemClock.elapsedRealtimeNanos()), Long.valueOf(this.f14464m), Long.valueOf(Process.getElapsedCpuTime()), Long.valueOf(this.f14465n));
                    }
                    return null;
                }
                AndroidProfiler.b bVarM16524g = this.f14463l.m16524g(false, list);
                if (bVarM16524g == null) {
                    return null;
                }
                long j9 = bVarM16524g.f14436a - this.f14464m;
                ArrayList arrayList = new ArrayList(1);
                ProfilingTransactionData profilingTransactionData3 = this.f14462k;
                if (profilingTransactionData3 != null) {
                    arrayList.add(profilingTransactionData3);
                }
                this.f14462k = null;
                this.f14460i = 0;
                ActivityManager.MemoryInfo memoryInfoM16533d = m16533d();
                String string = memoryInfoM16533d != null ? Long.toString(memoryInfoM16533d.totalMem) : "0";
                String[] strArr = Build.SUPPORTED_ABIS;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ProfilingTransactionData) it.next()).m16295k(Long.valueOf(bVarM16524g.f14436a), Long.valueOf(this.f14464m), Long.valueOf(bVarM16524g.f14437b), Long.valueOf(this.f14465n));
                    arrayList = arrayList;
                }
                return new ProfilingTraceData(bVarM16524g.f14438c, this.f14466o, arrayList, str, str2, str3, Long.toString(j9), this.f14458g.m16628d(), (strArr == null || strArr.length <= 0) ? "" : strArr[0], new Callable() { // from class: io.sentry.android.core.C
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return AndroidTransactionProfiler.m16532f();
                    }
                }, this.f14458g.m16626b(), this.f14458g.m16627c(), this.f14458g.m16629e(), this.f14458g.m16630f(), string, sentryOptions.getProguardUuid(), sentryOptions.getRelease(), sentryOptions.getEnvironment(), (bVarM16524g.f14440e || z9) ? "timeout" : "normal", bVarM16524g.f14439d);
            }
            this.f14453b.mo15857c(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public boolean isRunning() {
        return this.f14460i != 0;
    }

    @Override // io.sentry.ITransactionProfiler
    public synchronized void start() {
        try {
            if (this.f14458g.m16628d() < 22) {
                return;
            }
            m16534e();
            int i9 = this.f14460i + 1;
            this.f14460i = i9;
            if (i9 == 1 && m16535g()) {
                this.f14453b.mo15857c(SentryLevel.DEBUG, "Profiler started.", new Object[0]);
            } else {
                this.f14460i--;
                this.f14453b.mo15857c(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public AndroidTransactionProfiler(Context context, BuildInfoProvider buildInfoProvider, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, boolean z9, int i9, ISentryExecutorService iSentryExecutorService) {
        this.f14459h = false;
        this.f14460i = 0;
        this.f14463l = null;
        this.f14452a = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "The application context is required");
        this.f14453b = (ILogger) Objects.m18574c(iLogger, "ILogger is required");
        this.f14461j = (SentryFrameMetricsCollector) Objects.m18574c(sentryFrameMetricsCollector, "SentryFrameMetricsCollector is required");
        this.f14458g = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "The BuildInfoProvider is required.");
        this.f14454c = str;
        this.f14455d = z9;
        this.f14456e = i9;
        this.f14457f = (ISentryExecutorService) Objects.m18574c(iSentryExecutorService, "The ISentryExecutorService is required.");
        this.f14466o = DateUtils.m17631c();
    }
}
