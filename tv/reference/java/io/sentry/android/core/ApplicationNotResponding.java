package io.sentry.android.core;

import io.sentry.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class ApplicationNotResponding extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final Thread f14418e;

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        Thread thread2 = (Thread) Objects.m18574c(thread, "Thread must be provided.");
        this.f14418e = thread2;
        setStackTrace(thread2.getStackTrace());
    }

    /* JADX INFO: renamed from: a */
    public Thread m16517a() {
        return this.f14418e;
    }
}
