package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import io.sentry.CpuCollectionData;
import io.sentry.DateUtils2;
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
/* JADX INFO: loaded from: classes3.dex */
public class AndroidProfiler {

    /* JADX INFO: renamed from: b */
    public final File f34272b;

    /* JADX INFO: renamed from: c */
    public final int f34273c;

    /* JADX INFO: renamed from: f */
    public String f34276f;

    /* JADX INFO: renamed from: g */
    public final SentryFrameMetricsCollector f34277g;

    /* JADX INFO: renamed from: l */
    public final BuildInfoProvider f34282l;

    /* JADX INFO: renamed from: m */
    public final ISentryExecutorService f34283m;

    /* JADX INFO: renamed from: n */
    public final ILogger f34284n;

    /* JADX INFO: renamed from: a */
    public long f34271a = 0;

    /* JADX INFO: renamed from: d */
    public Future<?> f34274d = null;

    /* JADX INFO: renamed from: e */
    public File f34275e = null;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<ProfileMeasurementValue> f34278h = new ArrayDeque<>();

    /* JADX INFO: renamed from: i */
    public final ArrayDeque<ProfileMeasurementValue> f34279i = new ArrayDeque<>();

    /* JADX INFO: renamed from: j */
    public final ArrayDeque<ProfileMeasurementValue> f34280j = new ArrayDeque<>();

    /* JADX INFO: renamed from: k */
    public final Map<String, ProfileMeasurement> f34281k = new HashMap();

    /* JADX INFO: renamed from: o */
    public boolean f34285o = false;

    /* JADX INFO: renamed from: io.sentry.android.core.B$a */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public class a implements SentryFrameMetricsCollector.b {

        /* JADX INFO: renamed from: a */
        public float f34286a = 0.0f;

        public a() {
        }

        @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.b
        /* JADX INFO: renamed from: d */
        public void mo30708d(long j10, long j11, long j12, long j13, boolean z9, boolean z10, float f10) {
            long jNanoTime = ((j11 - System.nanoTime()) + SystemClock.elapsedRealtimeNanos()) - AndroidProfiler.this.f34271a;
            if (jNanoTime < 0) {
                return;
            }
            if (z10) {
                AndroidProfiler.this.f34280j.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Long.valueOf(j12)));
            } else if (z9) {
                AndroidProfiler.this.f34279i.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Long.valueOf(j12)));
            }
            if (f10 != this.f34286a) {
                this.f34286a = f10;
                AndroidProfiler.this.f34278h.addLast(new ProfileMeasurementValue(Long.valueOf(jNanoTime), Float.valueOf(f10)));
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.B$b */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final long f34288a;

        /* JADX INFO: renamed from: b */
        public final long f34289b;

        /* JADX INFO: renamed from: c */
        public final File f34290c;

        /* JADX INFO: renamed from: d */
        public final Map<String, ProfileMeasurement> f34291d;

        /* JADX INFO: renamed from: e */
        public final boolean f34292e;

        public b(long j10, long j11, boolean z9, File file, Map<String, ProfileMeasurement> map) {
            this.f34288a = j10;
            this.f34290c = file;
            this.f34289b = j11;
            this.f34291d = map;
            this.f34292e = z9;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.B$c */
    /* JADX INFO: compiled from: AndroidProfiler.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f34293a;

        /* JADX INFO: renamed from: b */
        public final long f34294b;

        /* JADX INFO: renamed from: c */
        public final Date f34295c;

        public c(long j10, long j11, Date date) {
            this.f34293a = j10;
            this.f34294b = j11;
            this.f34295c = date;
        }
    }

    public AndroidProfiler(String str, int i10, SentryFrameMetricsCollector sentryFrameMetricsCollector, ISentryExecutorService iSentryExecutorService, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f34272b = new File((String) Objects.m32754c(str, "TracesFilesDirPath is required"));
        this.f34273c = i10;
        this.f34284n = (ILogger) Objects.m32754c(iLogger, "Logger is required");
        this.f34283m = (ISentryExecutorService) Objects.m32754c(iSentryExecutorService, "ExecutorService is required.");
        this.f34277g = (SentryFrameMetricsCollector) Objects.m32754c(sentryFrameMetricsCollector, "SentryFrameMetricsCollector is required");
        this.f34282l = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "The BuildInfoProvider is required.");
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m30703f() {
        try {
            Future<?> future = this.f34274d;
            if (future != null) {
                future.cancel(true);
                this.f34274d = null;
            }
            if (this.f34285o) {
                m30704g(true, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public synchronized b m30704g(boolean z9, List<PerformanceCollectionData> list) {
        if (!this.f34285o) {
            this.f34284n.mo30037c(SentryLevel.WARNING, "Profiler not running", new Object[0]);
            return null;
        }
        if (this.f34282l.m30808d() < 21) {
            return null;
        }
        try {
            Debug.stopMethodTracing();
        } catch (Throwable th) {
            try {
                this.f34284n.mo30036b(SentryLevel.ERROR, "Error while stopping profiling: ", th);
            } catch (Throwable th2) {
                this.f34285o = false;
                throw th2;
            }
        }
        this.f34285o = false;
        this.f34277g.m31035n(this.f34276f);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        if (this.f34275e == null) {
            this.f34284n.mo30037c(SentryLevel.ERROR, "Trace file does not exists", new Object[0]);
            return null;
        }
        if (!this.f34279i.isEmpty()) {
            this.f34281k.put("slow_frame_renders", new ProfileMeasurement("nanosecond", this.f34279i));
        }
        if (!this.f34280j.isEmpty()) {
            this.f34281k.put("frozen_frame_renders", new ProfileMeasurement("nanosecond", this.f34280j));
        }
        if (!this.f34278h.isEmpty()) {
            this.f34281k.put("screen_frame_rates", new ProfileMeasurement("hz", this.f34278h));
        }
        m30706i(list);
        Future<?> future = this.f34274d;
        if (future != null) {
            future.cancel(true);
            this.f34274d = null;
        }
        return new b(jElapsedRealtimeNanos, elapsedCpuTime, z9, this.f34275e, this.f34281k);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m30705h() {
        m30704g(true, null);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: i */
    public final void m30706i(List<PerformanceCollectionData> list) {
        if (this.f34282l.m30808d() < 21) {
            return;
        }
        long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f34271a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    for (PerformanceCollectionData performanceCollectionData : list) {
                        CpuCollectionData cpuCollectionDataM30354c = performanceCollectionData.m30354c();
                        MemoryCollectionData memoryCollectionDataM30355d = performanceCollectionData.m30355d();
                        if (cpuCollectionDataM30354c != null) {
                            arrayDeque3.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(cpuCollectionDataM30354c.m31737b()) + jElapsedRealtimeNanos), Double.valueOf(cpuCollectionDataM30354c.m31736a())));
                        }
                        if (memoryCollectionDataM30355d != null && memoryCollectionDataM30355d.m32793b() > -1) {
                            arrayDeque.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(memoryCollectionDataM30355d.m32792a()) + jElapsedRealtimeNanos), Long.valueOf(memoryCollectionDataM30355d.m32793b())));
                        }
                        if (memoryCollectionDataM30355d != null && memoryCollectionDataM30355d.m32794c() > -1) {
                            arrayDeque2.add(new ProfileMeasurementValue(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(memoryCollectionDataM30355d.m32792a()) + jElapsedRealtimeNanos), Long.valueOf(memoryCollectionDataM30355d.m32794c())));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f34281k.put("cpu_usage", new ProfileMeasurement("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f34281k.put("memory_footprint", new ProfileMeasurement("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.f34281k.put("memory_native_footprint", new ProfileMeasurement("byte", arrayDeque2));
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public synchronized c m30707j() {
        int i10 = this.f34273c;
        if (i10 == 0) {
            this.f34284n.mo30037c(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i10));
            return null;
        }
        if (this.f34285o) {
            this.f34284n.mo30037c(SentryLevel.WARNING, "Profiling has already started...", new Object[0]);
            return null;
        }
        if (this.f34282l.m30808d() < 21) {
            return null;
        }
        this.f34275e = new File(this.f34272b, UUID.randomUUID() + ".trace");
        this.f34281k.clear();
        this.f34278h.clear();
        this.f34279i.clear();
        this.f34280j.clear();
        this.f34276f = this.f34277g.m31034m(new a());
        try {
            this.f34274d = this.f34283m.mo30158b(new Runnable() { // from class: io.sentry.android.core.A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34219e.m30705h();
                }
            }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        } catch (RejectedExecutionException e10) {
            this.f34284n.mo30036b(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e10);
        }
        this.f34271a = SystemClock.elapsedRealtimeNanos();
        Date dateM31811c = DateUtils2.m31811c();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        try {
            Debug.startMethodTracingSampling(this.f34275e.getPath(), 3000000, this.f34273c);
            this.f34285o = true;
            return new c(this.f34271a, elapsedCpuTime, dateM31811c);
        } catch (Throwable th) {
            m30704g(false, null);
            this.f34284n.mo30036b(SentryLevel.ERROR, "Unable to start a profile: ", th);
            this.f34285o = false;
            return null;
        }
    }
}
