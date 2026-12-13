package io.sentry.exception;

import io.sentry.protocol.Mechanism;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.exception.a, reason: use source file name */
/* JADX INFO: compiled from: ExceptionMechanismException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionMechanismException extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final Mechanism f15422e;

    /* JADX INFO: renamed from: i */
    public final Throwable f15423i;

    /* JADX INFO: renamed from: j */
    public final Thread f15424j;

    /* JADX INFO: renamed from: k */
    public final boolean f15425k;

    public ExceptionMechanismException(Mechanism mechanism, Throwable th, Thread thread, boolean z9) {
        this.f15422e = (Mechanism) Objects.m18574c(mechanism, "Mechanism is required.");
        this.f15423i = (Throwable) Objects.m18574c(th, "Throwable is required.");
        this.f15424j = (Thread) Objects.m18574c(thread, "Thread is required.");
        this.f15425k = z9;
    }

    /* JADX INFO: renamed from: a */
    public Mechanism m17535a() {
        return this.f15422e;
    }

    /* JADX INFO: renamed from: b */
    public Thread m17536b() {
        return this.f15424j;
    }

    /* JADX INFO: renamed from: c */
    public Throwable m17537c() {
        return this.f15423i;
    }

    /* JADX INFO: renamed from: d */
    public boolean m17538d() {
        return this.f15425k;
    }

    public ExceptionMechanismException(Mechanism mechanism, Throwable th, Thread thread) {
        this(mechanism, th, thread, false);
    }
}
