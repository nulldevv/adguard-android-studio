package io.sentry.exception;

import io.sentry.protocol.Mechanism;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.exception.a, reason: use source file name */
/* JADX INFO: compiled from: ExceptionMechanismException.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExceptionMechanismException extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final Mechanism f35274e;

    /* JADX INFO: renamed from: i */
    public final Throwable f35275i;

    /* JADX INFO: renamed from: j */
    public final Thread f35276j;

    /* JADX INFO: renamed from: k */
    public final boolean f35277k;

    public ExceptionMechanismException(Mechanism mechanism, Throwable th, Thread thread, boolean z9) {
        this.f35274e = (Mechanism) Objects.m32754c(mechanism, "Mechanism is required.");
        this.f35275i = (Throwable) Objects.m32754c(th, "Throwable is required.");
        this.f35276j = (Thread) Objects.m32754c(thread, "Thread is required.");
        this.f35277k = z9;
    }

    /* JADX INFO: renamed from: a */
    public Mechanism m31715a() {
        return this.f35274e;
    }

    /* JADX INFO: renamed from: b */
    public Thread m31716b() {
        return this.f35276j;
    }

    /* JADX INFO: renamed from: c */
    public Throwable m31717c() {
        return this.f35275i;
    }

    /* JADX INFO: renamed from: d */
    public boolean m31718d() {
        return this.f35277k;
    }

    public ExceptionMechanismException(Mechanism mechanism, Throwable th, Thread thread) {
        this(mechanism, th, thread, false);
    }
}
