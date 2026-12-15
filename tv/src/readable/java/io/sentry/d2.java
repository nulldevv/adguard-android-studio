package io.sentry;

import java.time.Instant;

/** SentryInstantDate.java */
public final class d2 extends z1 {
    public final Instant e;

    public d2() {
        this(Instant.now());
    }

    public d2(Instant instant) {
        this.e = instant;
    }

    public long j() {
        return j.m(this.e.getEpochSecond()) + this.e.getNano();
    }
}
