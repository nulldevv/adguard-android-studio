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
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidCpuCollector implements IPerformanceSnapshotCollector {

    /* JADX INFO: renamed from: h */
    public final ILogger f14838h;

    /* JADX INFO: renamed from: i */
    public final BuildInfoProvider f14839i;

    /* JADX INFO: renamed from: a */
    public long f14831a = 0;

    /* JADX INFO: renamed from: b */
    public long f14832b = 0;

    /* JADX INFO: renamed from: c */
    public long f14833c = 1;

    /* JADX INFO: renamed from: d */
    public long f14834d = 1;

    /* JADX INFO: renamed from: e */
    public final long f14835e = 1000000000;

    /* JADX INFO: renamed from: f */
    public double f14836f = 1.0E9d / 1;

    /* JADX INFO: renamed from: g */
    public final File f14837g = new File("/proc/self/stat");

    /* JADX INFO: renamed from: j */
    public boolean f14840j = false;

    /* JADX INFO: renamed from: k */
    public final Pattern f14841k = Pattern.compile("[\n\t\r ]");

    public AndroidCpuCollector(ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        this.f14838h = (ILogger) Objects.m18574c(iLogger, "Logger is required.");
        this.f14839i = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "BuildInfoProvider is required.");
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public void mo16197c(PerformanceCollectionData performanceCollectionData) {
        if (this.f14839i.m16628d() < 21 || !this.f14840j) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j9 = jElapsedRealtimeNanos - this.f14831a;
        this.f14831a = jElapsedRealtimeNanos;
        long jM16923d = m16923d();
        long j10 = jM16923d - this.f14832b;
        this.f14832b = jM16923d;
        performanceCollectionData.m16172a(new CpuCollectionData(System.currentTimeMillis(), ((j10 / j9) / this.f14834d) * 100.0d));
    }

    /* JADX INFO: renamed from: d */
    public final long m16923d() {
        String strM18536c;
        try {
            strM18536c = FileUtils.m18536c(this.f14837g);
        } catch (IOException e9) {
            this.f14840j = false;
            this.f14838h.mo15856b(SentryLevel.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", e9);
            strM18536c = null;
        }
        if (strM18536c != null) {
            String[] strArrSplit = this.f14841k.split(strM18536c.trim());
            try {
                return (long) ((Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16])) * this.f14836f);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
                this.f14838h.mo15856b(SentryLevel.ERROR, "Error parsing /proc/self/stat file.", e10);
            }
        }
        return 0L;
    }

    @Override // io.sentry.IPerformanceSnapshotCollector
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public void mo16198e() {
        if (this.f14839i.m16628d() < 21) {
            this.f14840j = false;
            return;
        }
        this.f14840j = true;
        this.f14833c = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.f14834d = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f14836f = 1.0E9d / this.f14833c;
        this.f14832b = m16923d();
    }
}
