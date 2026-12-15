package io.sentry.android.core;

import io.sentry.util.p;

final class ApplicationNotResponding extends RuntimeException {
    public final Thread e;

    public ApplicationNotResponding(String text, Thread thread) {
        super(text);
        Thread thread2 = (Thread)p.c(thread, "Thread must be provided.");
        this.e = thread2;
        this.setStackTrace(thread2.getStackTrace());
    }

    public Thread a() {
        return this.e;
    }
}
