package io.sentry;

import java.time.Instant;

/* JADX INFO: renamed from: io.sentry.d2, reason: use source file name */
/* JADX INFO: compiled from: SentryInstantDate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryInstantDate extends SentryDate {

    /* JADX INFO: renamed from: e */
    public final Instant f35237e;

    public SentryInstantDate() {
        this(Instant.now());
    }

    @Override // io.sentry.SentryDate
    /* JADX INFO: renamed from: j */
    public long mo31685j() {
        return DateUtils2.m31821m(this.f35237e.getEpochSecond()) + ((long) this.f35237e.getNano());
    }

    public SentryInstantDate(Instant instant) {
        this.f35237e = instant;
    }
}
