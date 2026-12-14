package io.sentry;

/** SentryAutoDateProvider.java */
public final class t1 implements io.sentry.A1 {
    public final io.sentry.A1 a;

    public t1() {
        boolean flag = io.sentry.t1.a();
        if (!flag) {
            io.sentry.l2 item = new io.sentry.l2();
            this.a = item;
            return;
        }
        io.sentry.e2 item2 = new io.sentry.e2();
        this.a = item2;
    }

    public static boolean a() {
        boolean flag = io.sentry.util.r.c();
        if (!flag) {
            return false;
        }
        boolean flag2 = io.sentry.util.r.b();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public io.sentry.z1 now() {
        io.sentry.A1 item = this.a;
        return item.now();
    }
}
