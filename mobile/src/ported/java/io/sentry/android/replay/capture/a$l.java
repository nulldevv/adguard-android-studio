package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$l implements w7.d {
    public final java.util.concurrent.atomic.AtomicReference a;
    public final io.sentry.android.replay.capture.a b;
    public final String c;
    public final io.sentry.android.replay.capture.a d;
    public final String e;

    public a$l(Object object, io.sentry.android.replay.capture.a item, String text, io.sentry.android.replay.capture.a item2, String text2) {
        this.b = item;
        this.c = text;
        this.d = item2;
        this.e = text2;
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference(object);
        this.a = atomicReference;
    }

    private final void c(t7.a item) {
        io.sentry.android.replay.capture.a item2 = this.b;
        io.sentry.q2 item3 = io.sentry.android.replay.capture.a.b(item2);
        io.sentry.util.thread.a item4 = item3.getMainThreadChecker();
        boolean flag = item4.a();
        if (!flag) {
            item.invoke();
            return;
        }
        io.sentry.android.replay.capture.a item5 = this.b;
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = io.sentry.android.replay.capture.a.d(item5);
        io.sentry.android.replay.capture.a item6 = this.b;
        io.sentry.q2 item7 = io.sentry.android.replay.capture.a.b(item6);
        io.sentry.android.replay.capture.a$l$a item8 = new io.sentry.android.replay.capture.a$l$a(item);
        io.sentry.android.replay.util.g.h((java.util.concurrent.ExecutorService) scheduledExecutorService, item7, "CaptureStrategy.runInBackground", (Runnable) item8);
    }

    public Object a(Object object, A7.k property) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        return atomicReference.get();
    }

    public void b(Object object, A7.k property, Object object2) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        Object object3 = atomicReference.getAndSet(object2);
        boolean flag = kotlin.jvm.internal.p.b(object3, object2);
        if (flag) {
            return;
        }
        String text = this.c;
        io.sentry.android.replay.capture.a item = this.d;
        String text2 = this.e;
        io.sentry.android.replay.capture.a$l$b item2 = new io.sentry.android.replay.capture.a$l$b(text, object3, object2, item, text2);
        this.c((t7.a) item2);
    }
}
