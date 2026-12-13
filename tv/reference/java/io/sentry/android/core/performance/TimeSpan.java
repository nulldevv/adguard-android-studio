package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.DateUtils;
import io.sentry.SentryDate;
import io.sentry.SentryLongDate;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.performance.f, reason: use source file name */
/* JADX INFO: compiled from: TimeSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class TimeSpan implements Comparable<TimeSpan> {

    /* JADX INFO: renamed from: e */
    public String f14817e;

    /* JADX INFO: renamed from: i */
    public long f14818i;

    /* JADX INFO: renamed from: j */
    public long f14819j;

    /* JADX INFO: renamed from: k */
    public long f14820k;

    /* JADX INFO: renamed from: l */
    public long f14821l;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(TimeSpan timeSpan) {
        return Long.compare(this.f14819j, timeSpan.f14819j);
    }

    /* JADX INFO: renamed from: e */
    public String m16904e() {
        return this.f14817e;
    }

    /* JADX INFO: renamed from: f */
    public long m16905f() {
        if (m16916r()) {
            return this.f14821l - this.f14820k;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    public SentryDate m16906g() {
        if (m16916r()) {
            return new SentryLongDate(DateUtils.m17636h(m16907i()));
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public long m16907i() {
        if (m16915q()) {
            return this.f14819j + m16905f();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: j */
    public double m16908j() {
        return DateUtils.m17637i(m16907i());
    }

    /* JADX INFO: renamed from: k */
    public SentryDate m16909k() {
        if (m16915q()) {
            return new SentryLongDate(DateUtils.m17636h(m16910l()));
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public long m16910l() {
        return this.f14819j;
    }

    /* JADX INFO: renamed from: m */
    public double m16911m() {
        return DateUtils.m17637i(this.f14819j);
    }

    /* JADX INFO: renamed from: n */
    public long m16912n() {
        return this.f14820k;
    }

    /* JADX INFO: renamed from: o */
    public boolean m16913o() {
        return this.f14820k == 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m16914p() {
        return this.f14821l == 0;
    }

    /* JADX INFO: renamed from: q */
    public boolean m16915q() {
        return this.f14820k != 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m16916r() {
        return this.f14821l != 0;
    }

    /* JADX INFO: renamed from: s */
    public void m16917s(String str) {
        this.f14817e = str;
    }

    /* JADX INFO: renamed from: t */
    public void m16918t(long j9) {
        this.f14819j = j9;
    }

    /* JADX INFO: renamed from: u */
    public void m16919u(long j9) {
        this.f14820k = j9;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f14820k;
        this.f14819j = System.currentTimeMillis() - jUptimeMillis;
        this.f14818i = System.nanoTime() - TimeUnit.MILLISECONDS.toNanos(jUptimeMillis);
    }

    /* JADX INFO: renamed from: v */
    public void m16920v(long j9) {
        this.f14821l = j9;
    }

    /* JADX INFO: renamed from: w */
    public void m16921w() {
        this.f14821l = SystemClock.uptimeMillis();
    }
}
