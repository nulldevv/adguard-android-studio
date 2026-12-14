package io.sentry;

/** R8$$SyntheticClass */
public final class j1 implements io.sentry.h1 {
    public final io.sentry.ILogger a;
    public final String b;
    public final io.sentry.p c;
    public final java.io.File d;

    public j1(io.sentry.ILogger iLogger, String text, io.sentry.p item, java.io.File file) {
        this.a = iLogger;
        this.b = text;
        this.c = item;
        this.d = file;
    }

    public final void a() {
        io.sentry.ILogger iLogger = this.a;
        String text = this.b;
        io.sentry.p item = this.c;
        java.io.File file = this.d;
        io.sentry.k1.b(iLogger, text, item, file);
    }
}
