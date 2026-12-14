package io.sentry.android.core;

/** AnrV2Integration.java */
public final class AnrV2Integration$b extends io.sentry.hints.d implements io.sentry.hints.c, io.sentry.hints.a {
    public final long d;
    public final boolean e;
    public final boolean f;

    public AnrV2Integration$b(long value, io.sentry.ILogger iLogger, long value2, boolean flag, boolean flag2) {
        super(value, iLogger);
        this.d = value2;
        this.e = flag;
        this.f = flag2;
    }

    public boolean a() {
        return this.e;
    }

    public Long c() {
        long value = this.d;
        return Long.valueOf(value);
    }

    public boolean d() {
        return false;
    }

    public boolean f(io.sentry.protocol.r item) {
        return true;
    }

    public String g() {
        boolean flag = this.f;
        if (!flag) {
            return "anr_foreground";
        }
        return "anr_background";
    }

    public void h(io.sentry.protocol.r item) {

    }
}
