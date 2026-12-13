package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import io.sentry.CpuCollectionData;
import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.MemoryCollectionData;
import io.sentry.PerformanceCollectionData;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.profilemeasurements.ProfileMeasurementValue;
import io.sentry.util.Objects;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.B, reason: use source file name */
/* JADX INFO: compiled from: AndroidProfiler.java */
/* JADX INFO: loaded from: classes2.dex */
public class AndroidProfiler {

    /* JADX INFO: renamed from: b */
    public final File f14420b;

    /* JADX INFO: renamed from: c */
    public final int f14421c;

    /* JADX INFO: renamed from: f */
    public String f14424f;

    /* JADX INFO: renamed from: g */
    public final SentryFrameMetricsCollector f14425g;

    /* JADX INFO: renamed from: l */
    public final BuildInfoProvider f14430l;

    /* JADX INFO: renamed from: m */
    public final ISentryExecutorService f14431m;

    /* JADX INFO: renamed from: n */
    public final ILogger f14432n;

    /* JADX INFO: renamed from: a */
    public long f14419a = 0;

    /* JADX INFO: renamed from: d */
    public Future<?> f14422d = null;

    /* JADX INFO: renamed from: e */
    public File f14423e = null;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<ProfileMeasurementValue> f14426h = new ArrayDeque<>();

    /* JADX INFO: renamed from: i */
    public final ArrayDeque<ProfileMeasurementValue> f14427i = new ArrayDeque<>();

    /* JADX INFO: renamed from: j */
    public final ArrayDeque<ProfileMeasurementValue> f14428j = new ArrayDeque<>();

    /* JADX INFO: renamed from: k */
    public final Map<String, ProfileMeasurement> f14429k = new HashMap();

    /* JADX INFO: renamed from: o */
    public boolean f14433o = false;

    /* JADX INFO: renamed from: io.sentry.android.core.B$a */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public class a implements SentryFrameMetricsCollector.b {

        /* JADX INFO: renamed from: a */
        public float f14434a = 0.0f;

        public a() {
        }

        @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.b
        /* JADX INFO: renamed from: d */
        public void mo16528d(long j9, long j10, long j11, long j12, boolean z9, boolean z10, float f9) {
            long jNanoTime = ((j10 - System.nanoTime()) + SystemClock.elapsedRealtimeNanos()) - AndroidProfiler.this.f14419a;
            if (jNanoTime < 0) {
                return;
            }
            if (z10) {
                AndroidProfiler.this.f14428j.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Long.valueOf(j11)));
            } else if (z9) {
                AndroidProfiler.this.f14427i.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Long.valueOf(j11)));
            }
            if (f9 != this.f14434a) {
                this.f14434a = f9;
                AndroidProfiler.this.f14426h.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Float.valueOf(f9)));
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.B$b */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final long f14436a;

        /* JADX INFO: renamed from: b */
        public final long f14437b;

        /* JADX INFO: renamed from: c */
        public final File f14438c;

        /* JADX INFO: renamed from: d */
        public final Map<String, ProfileMeasurement> f14439d;

        /* JADX INFO: renamed from: e */
        public final boolean f14440e;

        public b(long j9, long j10, boolean z9, File file, Map<String, ProfileMeasurement> map) {
            this.f14436a = j9;
            this.f14438c = file;
            this.f14437b = j10;
            this.f14439d = map;
            this.f14440e = z9;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.B$c */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f14441a;

        /* JADX INFO: renamed from: b */
        public final long f14442b;

        /* JADX INFO: renamed from: c */
        public final Date f14443c;

        public c(long j9, long j10, Date date) {
            this.f14441a = j9;
            this.f14442b = j10;
            this.f14443c = date;
        }
    }

    public AndroidProfiler(String str, int i9, SentryFrameMetricsCollector sentryFrameMetricsCollector, ISentryExecutorService iSentryExecutorService, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f14420b = new File((String) Objects.m18574c(str, "TracesFilesDirPath is required"));
        this.f14421c = i9;
        this.f14432n = (ILogger) Objects.m18574c(iLogger, "Logger is required");
        this.f14431m = (ISentryExecutorService) Objects.m18574c(iSentryExecutorService, "ExecutorService is required.");
        this.f14425g = (SentryFrameMetricsCollector) Objects.m18574c(sentryFrameMetricsCollector, "SentryFrameMetricsCollector is required");
        this.f14430l = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "The BuildInfoProvider is required.");
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m16523f() {
        try {
            Future<?> future = this.f14422d;
            if (future != null) {
                future.cancel(true);
                this.f14422d = null;
            }
            if (this.f14433o) {
                m16524g(true, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public synchronized b m16524g(boolean z9, List<PerformanceCollectionData> list) {
        if (!this.f14433o) {
            this.f14432n.mo15857c(SentryLevel.WARNING, "Profiler not running", new Object[0]);
            return null;
        }
        if (this.f14430l.m16628d() < 21) {
            return null;
        }
        try {
            Debug.stopMethodTracing();
        } catch (Throwable th) {
            try {
                this.f14432n.mo15856b(SentryLevel.ERROR, "Error while stopping profiling: ", th);
            } catch (Throwable th2) {
                this.f14433o = false;
                throw th2;
            }
        }
        this.f14433o = false;
        this.f14425g.m16856n(this.f14424f);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        if (this.f14423e == null) {
            this.f14432n.mo15857c(SentryLevel.ERROR, "Trace file does not exists", new Object[0]);
            return null;
        }
        if (!this.f14427i.isEmpty()) {
            this.f14429k.put("slow_frame_renders", new ProfileMeasurement("nanosecond", this.f14427i));
        }
        if (!this.f14428j.isEmpty()) {
            this.f14429k.put("frozen_frame_renders", new ProfileMeasurement("nanosecond", this.f14428j));
        }
        if (!this.f14426h.isEmpty()) {
            this.f14429k.put("screen_frame_rates", new ProfileMeasurement("hz", this.f14426h));
        }
        m16526i(list);
        Future<?> future = this.f14422d;
        if (future != null) {
            future.cancel(true);
            this.f14422d = null;
        }
        return new b(jElapsedRealtimeNanos, elapsedCpuTime, z9, this.f14423e, this.f14429k);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m16525h() {
        m16524g(true, null);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: i */
    public final void m16526i(List<PerformanceCollectionData> list) {
        if (this.f14430l.m16628d() < 21) {
            return;
        }
        long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f14419a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    for (PerformanceCollectionData performanceCollectionData : list) {
                        CpuCollectionData cpuCollectionDataM16174c = performanceCollectionData.m16174c();
                        MemoryCollectionData memoryCollectionDataM16175d = performanceCollectionData.m16175d();
                        if (cpuCollectionDataM16174c != null) {
                            arrayDeque3.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(cpuCollectionDataM16174c.m17557b()) + jElapsedRealtimeNanos), Double.valueOf(cpuCollectionDataM16174c.m17556a())));
                        }
                        if (memoryCollectionDataM16175d != null && memoryCollectionDataM16175d.m18613b() > -1) {
                            arrayDeque.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(memoryCollectionDataM16175d.m18612a()) + jElapsedRealtimeNanos), Long.valueOf(memoryCollectionDataM16175d.m18613b())));
                        }
                        if (memoryCollectionDataM16175d != null && memoryCollectionDataM16175d.m18614c() > -1) {
                            arrayDeque2.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(memoryCollectionDataM16175d.m18612a()) + jElapsedRealtimeNanos), Long.valueOf(memoryCollectionDataM16175d.m18614c())));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f14429k.put("cpu_usage", new ProfileMeasurement("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f14429k.put("memory_footprint", new ProfileMeasurement("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.f14429k.put("memory_native_footprint", new ProfileMeasurement("byte", arrayDeque2));
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public synchronized c m16527j() {
        int i9 = this.f14421c;
        if (i9 == 0) {
            this.f14432n.mo15857c(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i9));
            return null;
        }
        if (this.f14433o) {
            this.f14432n.mo15857c(SentryLevel.WARNING, "Profiling has already started...", new Object[0]);
            return null;
        }
        if (this.f14430l.m16628d() < 21) {
            return null;
        }
        this.f14423e = new File(this.f14420b, UUID.randomUUID() + ".trace");
        this.f14429k.clear();
        this.f14426h.clear();
        this.f14427i.clear();
        this.f14428j.clear();
        this.f14424f = this.f14425g.m16855m(new a());
        try {
            this.f14422d = this.f14431m.mo15978b(new Runnable() { // from class: io.sentry.android.core.A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14367e.m16525h();
                }
            }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        } catch (RejectedExecutionException e9) {
            this.f14432n.mo15856b(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e9);
        }
        this.f14419a = SystemClock.elapsedRealtimeNanos();
        Date dateM17631c = DateUtils.m17631c();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        try {
            Debug.startMethodTracingSampling(this.f14423e.getPath(), 3000000, this.f14421c);
            this.f14433o = true;
            return new c(this.f14419a, elapsedCpuTime, dateM17631c);
        } catch (Throwable th) {
            m16524g(false, null);
            this.f14432n.mo15856b(SentryLevel.ERROR, "Unable to start a profile: ", th);
            this.f14433o = false;
            return null;
        }
    }
}
