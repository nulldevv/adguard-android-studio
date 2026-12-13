package io.sentry;

import java.time.Instant;

/* JADX INFO: renamed from: io.sentry.d2, reason: use source file name */
/* JADX INFO: compiled from: SentryInstantDate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryInstantDate extends SentryDate {

    /* JADX INFO: renamed from: e */
    public final Instant f15385e;

    public SentryInstantDate() {
        this(Instant.now());
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: j */
    public long mo17505j() {
        return DateUtils.m17641m(this.f15385e.getEpochSecond()) + ((long) this.f15385e.getNano());
    }

    public SentryInstantDate(Instant instant) {
        this.f15385e = instant;
    }
}
