package io.sentry.android.core.internal.util;

import io.sentry.transport.ICurrentDateProvider;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.g, reason: use source file name */
/* JADX INFO: compiled from: Debouncer.java */
/* JADX INFO: loaded from: classes2.dex */
public class Debouncer {

    /* JADX INFO: renamed from: a */
    public final long f14720a;

    /* JADX INFO: renamed from: b */
    public final ICurrentDateProvider f14721b;

    /* JADX INFO: renamed from: d */
    public final int f14723d;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f14722c = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    public final AtomicLong f14724e = new AtomicLong(0);

    public Debouncer(ICurrentDateProvider iCurrentDateProvider, long j9, int i9) {
        this.f14721b = iCurrentDateProvider;
        this.f14720a = j9;
        this.f14723d = i9 <= 0 ? 1 : i9;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16821a() {
        long jMo16682a = this.f14721b.mo16682a();
        if (this.f14724e.get() == 0 || this.f14724e.get() + this.f14720a <= jMo16682a) {
            this.f14722c.set(0);
            this.f14724e.set(jMo16682a);
            return false;
        }
        if (this.f14722c.incrementAndGet() < this.f14723d) {
            return false;
        }
        this.f14722c.set(0);
        return true;
    }
}
