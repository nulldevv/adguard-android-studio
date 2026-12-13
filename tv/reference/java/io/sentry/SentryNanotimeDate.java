package io.sentry;

import java.util.Date;

/* JADX INFO: renamed from: io.sentry.k2, reason: use source file name */
/* JADX INFO: compiled from: SentryNanotimeDate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryNanotimeDate extends SentryDate {

    /* JADX INFO: renamed from: e */
    public final Date f15518e;

    /* JADX INFO: renamed from: i */
    public final long f15519i;

    public SentryNanotimeDate() {
        this(DateUtils.m17631c(), System.nanoTime());
    }

    @Override // io.sentry.SentryDate, java.lang.Comparable
    /* JADX INFO: renamed from: d */
    public int compareTo(SentryDate sentryDate) {
        if (!(sentryDate instanceof SentryNanotimeDate)) {
            return super.compareTo(sentryDate);
        }
        SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
        long time = this.f15518e.getTime();
        long time2 = sentryNanotimeDate.f15518e.getTime();
        return time == time2 ? Long.valueOf(this.f15519i).compareTo(Long.valueOf(sentryNanotimeDate.f15519i)) : Long.valueOf(time).compareTo(Long.valueOf(time2));
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: e */
    public long mo17650e(SentryDate sentryDate) {
        return sentryDate instanceof SentryNanotimeDate ? this.f15519i - ((SentryNanotimeDate) sentryDate).f15519i : super.mo17650e(sentryDate);
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: i */
    public long mo17651i(SentryDate sentryDate) {
        if (sentryDate == null || !(sentryDate instanceof SentryNanotimeDate)) {
            return super.mo17651i(sentryDate);
        }
        SentryNanotimeDate sentryNanotimeDate = (SentryNanotimeDate) sentryDate;
        return compareTo(sentryDate) < 0 ? m17652k(this, sentryNanotimeDate) : m17652k(sentryNanotimeDate, this);
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: j */
    public long mo17505j() {
        return DateUtils.m17629a(this.f15518e);
    }

    /* JADX INFO: renamed from: k */
    public final long m17652k(SentryNanotimeDate sentryNanotimeDate, SentryNanotimeDate sentryNanotimeDate2) {
        return sentryNanotimeDate.mo17505j() + (sentryNanotimeDate2.f15519i - sentryNanotimeDate.f15519i);
    }

    public SentryNanotimeDate(Date date, long j9) {
        this.f15518e = date;
        this.f15519i = j9;
    }
}
