package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$k$b extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final Object i;
    public final Object j;
    public final io.sentry.android.replay.capture.a k;

    public a$k$b(String text, Object object, Object object2, io.sentry.android.replay.capture.a item) {
        super(0);
        this.e = text;
        this.i = object;
        this.j = object2;
        this.k = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        Object object = this.i;
        Object object2 = this.j;
        java.util.Date date = (java.util.Date) object2;
        java.util.Date date2 = (java.util.Date) object;
        io.sentry.android.replay.capture.a item = this.k;
        io.sentry.android.replay.h item2 = item.q();
        if (item2 == null) {
            return;
        }
        if (date != null) {
            String text = io.sentry.j.g(date);
            item2.s0("segment.timestamp", text);
            return;
        }
        item2.s0("segment.timestamp", (String) null);
    }
}
