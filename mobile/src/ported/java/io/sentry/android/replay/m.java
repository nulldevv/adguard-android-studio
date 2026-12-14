package io.sentry.android.replay;

/** Windows.kt */
public final class m {
    public static final io.sentry.android.replay.m a;
    public static final java.util.concurrent.CopyOnWriteArrayList b;
    public static final java.util.ArrayList c;

    static {
        io.sentry.android.replay.m item = new io.sentry.android.replay.m();
        a = item;
        io.sentry.android.replay.m$c item2 = new io.sentry.android.replay.m$c();
        b = item2;
        io.sentry.android.replay.m$a item3 = new io.sentry.android.replay.m$a();
        c = item3;
    }

    public m() {}

    public static void a() {
        io.sentry.android.replay.m.e();
    }

    public static final java.util.ArrayList b() {
        return io.sentry.android.replay.m.c;
    }

    public static final void e() {
        io.sentry.android.replay.u item = io.sentry.android.replay.u.a;
        io.sentry.android.replay.m$b item2 = io.sentry.android.replay.m$b.e;
        item.e((kotlin.jvm.functions.Function1) item2);
    }

    public final java.util.concurrent.CopyOnWriteArrayList c() {
        return io.sentry.android.replay.m.b;
    }

    public final io.sentry.android.replay.m d() {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        io.sentry.android.replay.l item = new io.sentry.android.replay.l();
        handler.postAtFrontOfQueue((Runnable) item);
        return this;
    }
}
