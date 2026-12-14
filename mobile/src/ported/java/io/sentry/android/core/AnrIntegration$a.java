package io.sentry.android.core;

/** AnrIntegration.java */
public final class AnrIntegration$a implements io.sentry.hints.a, io.sentry.hints.q {
    public final boolean a;

    public AnrIntegration$a(boolean flag) {
        this.a = flag;
    }

    public Long c() {
        return null;
    }

    public boolean d() {
        return true;
    }

    public String g() {
        boolean flag = this.a;
        if (!flag) {
            return "anr_foreground";
        }
        return "anr_background";
    }
}
