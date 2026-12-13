package io.sentry.android.core.internal.util;

import io.sentry.transport.ICurrentDateProvider;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.g, reason: use source file name */
/* JADX INFO: compiled from: Debouncer.java */
/* JADX INFO: loaded from: classes3.dex */
public class Debouncer {

    /* JADX INFO: renamed from: a */
    public final long f34572a;

    /* JADX INFO: renamed from: b */
    public final ICurrentDateProvider f34573b;

    /* JADX INFO: renamed from: d */
    public final int f34575d;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f34574c = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    public final AtomicLong f34576e = new AtomicLong(0);

    public Debouncer(ICurrentDateProvider iCurrentDateProvider, long j10, int i10) {
        this.f34573b = iCurrentDateProvider;
        this.f34572a = j10;
        this.f34575d = i10 <= 0 ? 1 : i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31001a() {
        long jMo30862a = this.f34573b.mo30862a();
        if (this.f34576e.get() == 0 || this.f34576e.get() + this.f34572a <= jMo30862a) {
            this.f34574c.set(0);
            this.f34576e.set(jMo30862a);
            return false;
        }
        if (this.f34574c.incrementAndGet() < this.f34575d) {
            return false;
        }
        this.f34574c.set(0);
        return true;
    }
}
