package io.sentry;

import java.util.Date;

/* JADX INFO: renamed from: io.sentry.k2, reason: use source file name */
/* JADX INFO: compiled from: SentryNanotimeDate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryNanotimeDate extends SentryDate {

    /* JADX INFO: renamed from: e */
    public final Date f35370e;

    /* JADX INFO: renamed from: i */
    public final long f35371i;

    public SentryNanotimeDate() {
        this(DateUtils2.m31811c(), System.nanoTime());
    }

    @Override // io.sentry.SentryDate, java.lang.Comparable
    /* JADX INFO: renamed from: c */
    public int compareTo(SentryDate sentryDate) {
        if (!(sentryDate instanceof SentryNanotimeDate)) {
            return super.compareTo(sentryDate);
        }
        SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
        long time = this.f35370e.getTime();
        long time2 = sentryNanotimeDate.f35370e.getTime();
        return time == time2 ? Long.valueOf(this.f35371i).compareTo(Long.valueOf(sentryNanotimeDate.f35371i)) : Long.valueOf(time).compareTo(Long.valueOf(time2));
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: d */
    public long mo31830d(SentryDate sentryDate) {
        return sentryDate instanceof SentryNanotimeDate ? this.f35371i - ((SentryNanotimeDate) sentryDate).f35371i : super.mo31830d(sentryDate);
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: i */
    public long mo31831i(SentryDate sentryDate) {
        if (sentryDate == null || !(sentryDate instanceof SentryNanotimeDate)) {
            return super.mo31831i(sentryDate);
        }
        SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
        return compareTo(sentryDate) < 0 ? m31832k(this, sentryNanotimeDate) : m31832k(sentryNanotimeDate, this);
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: j */
    public long mo31685j() {
        return DateUtils2.m31809a(this.f35370e);
    }

    /* JADX INFO: renamed from: k */
    public final long m31832k(SentryNanotimeDate sentryNanotimeDate, SentryNanotimeDate sentryNanotimeDate2) {
        return sentryNanotimeDate.mo31685j() + (sentryNanotimeDate2.f35371i - sentryNanotimeDate.f35371i);
    }

    public SentryNanotimeDate(Date date, long j10) {
        this.f35370e = date;
        this.f35371i = j10;
    }
}
