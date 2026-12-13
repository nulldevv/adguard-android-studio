package io.sentry.android.core;

import io.sentry.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class ApplicationNotResponding extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final Thread f34270e;

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        Thread thread2 = (Thread) Objects.m32754c(thread, "Thread must be provided.");
        this.f34270e = thread2;
        setStackTrace(thread2.getStackTrace());
    }

    /* JADX INFO: renamed from: a */
    public Thread m30697a() {
        return this.f34270e;
    }
}
