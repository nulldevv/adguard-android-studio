package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.DateUtils2;
import io.sentry.SentryDate;
import io.sentry.SentryLongDate;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.performance.f, reason: use source file name */
/* JADX INFO: compiled from: TimeSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class TimeSpan implements Comparable<TimeSpan> {

    /* JADX INFO: renamed from: e */
    public String f34669e;

    /* JADX INFO: renamed from: i */
    public long f34670i;

    /* JADX INFO: renamed from: j */
    public long f34671j;

    /* JADX INFO: renamed from: k */
    public long f34672k;

    /* JADX INFO: renamed from: l */
    public long f34673l;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(TimeSpan timeSpan) {
        return Long.compare(this.f34671j, timeSpan.f34671j);
    }

    /* JADX INFO: renamed from: d */
    public String m31083d() {
        return this.f34669e;
    }

    /* JADX INFO: renamed from: e */
    public long m31084e() {
        if (m31095r()) {
            return this.f34673l - this.f34672k;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public SentryDate m31085f() {
        if (m31095r()) {
            return new SentryLongDate(DateUtils2.m31816h(m31086i()));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public long m31086i() {
        if (m31094q()) {
            return this.f34671j + m31084e();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: j */
    public double m31087j() {
        return DateUtils2.m31817i(m31086i());
    }

    /* JADX INFO: renamed from: k */
    public SentryDate m31088k() {
        if (m31094q()) {
            return new SentryLongDate(DateUtils2.m31816h(m31089l()));
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public long m31089l() {
        return this.f34671j;
    }

    /* JADX INFO: renamed from: m */
    public double m31090m() {
        return DateUtils2.m31817i(this.f34671j);
    }

    /* JADX INFO: renamed from: n */
    public long m31091n() {
        return this.f34672k;
    }

    /* JADX INFO: renamed from: o */
    public boolean m31092o() {
        return this.f34672k == 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m31093p() {
        return this.f34673l == 0;
    }

    /* JADX INFO: renamed from: q */
    public boolean m31094q() {
        return this.f34672k != 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m31095r() {
        return this.f34673l != 0;
    }

    /* JADX INFO: renamed from: s */
    public void m31096s(String str) {
        this.f34669e = str;
    }

    /* JADX INFO: renamed from: t */
    public void m31097t(long j10) {
        this.f34671j = j10;
    }

    /* JADX INFO: renamed from: u */
    public void m31098u(long j10) {
        this.f34672k = j10;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f34672k;
        this.f34671j = System.currentTimeMillis() - jUptimeMillis;
        this.f34670i = System.nanoTime() - TimeUnit.MILLISECONDS.toNanos(jUptimeMillis);
    }

    /* JADX INFO: renamed from: v */
    public void m31099v(long j10) {
        this.f34673l = j10;
    }

    /* JADX INFO: renamed from: w */
    public void m31100w() {
        this.f34673l = SystemClock.uptimeMillis();
    }
}
