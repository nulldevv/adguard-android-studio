package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import io.sentry.CpuCollectionData;
import io.sentry.ILogger;
import io.sentry.IPerformanceSnapshotCollector;
import io.sentry.PerformanceCollectionData;
import io.sentry.SentryLevel;
import io.sentry.util.FileUtils;
import io.sentry.util.Objects;
import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.android.core.s, reason: use source file name */
/* JADX INFO: compiled from: AndroidCpuCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidCpuCollector implements IPerformanceSnapshotCollector {

    /* JADX INFO: renamed from: h */
    public final ILogger f34690h;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f34691i;

    /* JADX INFO: renamed from: a */
    public long f34683a = 0;

    /* JADX INFO: renamed from: b */
    public long f34684b = 0;

    /* JADX INFO: renamed from: c */
    public long f34685c = 1;

    /* JADX INFO: renamed from: d */
    public long f34686d = 1;

    /* JADX INFO: renamed from: e */
    public final long f34687e = 1000000000;

    /* JADX INFO: renamed from: f */
    public double f34688f = 1.0E9d / 1;

    /* JADX INFO: renamed from: g */
    public final File f34689g = new File("/proc/self/stat");

    /* JADX INFO: renamed from: j */
    public boolean f34692j = false;

    /* JADX INFO: renamed from: k */
    public final Pattern f34693k = Pattern.compile("[\n\t\r ]");

    public AndroidCpuCollector(ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f34690h = (ILogger) Objects.m32754c(iLogger, "Logger is required.");
        this.f34691i = (BuildInfoProvider) Objects.m32754c(buildInfoProvider, "BuildInfoProvider is required.");
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public void mo30377c(PerformanceCollectionData performanceCollectionData) {
        if (this.f34691i.m30808d() < 21 || !this.f34692j) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j10 = jElapsedRealtimeNanos - this.f34683a;
        this.f34683a = jElapsedRealtimeNanos;
        long jM31102d = m31102d();
        long j11 = jM31102d - this.f34684b;
        this.f34684b = jM31102d;
        performanceCollectionData.m30352a(new CpuCollectionData(System.currentTimeMillis(), ((j11 / j10) / this.f34686d) * 100.0d));
    }

    /* JADX INFO: renamed from: d */
    public final long m31102d() {
        String strM32716c;
        try {
            strM32716c = FileUtils.m32716c(this.f34689g);
        } catch (IOException e10) {
            this.f34692j = false;
            this.f34690h.mo30036b(SentryLevel.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", e10);
            strM32716c = null;
        }
        if (strM32716c != null) {
            String[] strArrSplit = this.f34693k.split(strM32716c.trim());
            try {
                return (long) ((Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16])) * this.f34688f);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e11) {
                this.f34690h.mo30036b(SentryLevel.ERROR, "Error parsing /proc/self/stat file.", e11);
            }
        }
        return 0L;
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public void mo30378e() {
        if (this.f34691i.m30808d() < 21) {
            this.f34692j = false;
            return;
        }
        this.f34692j = true;
        this.f34685c = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.f34686d = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f34688f = 1.0E9d / this.f34685c;
        this.f34684b = m31102d();
    }
}
