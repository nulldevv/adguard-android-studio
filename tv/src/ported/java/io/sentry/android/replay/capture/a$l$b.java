package io.sentry.android.replay.capture;

/** BaseCaptureStrategy.kt */
public final class a$l$b extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final Object i;
    public final Object j;
    public final io.sentry.android.replay.capture.a k;
    public final String l;

    public a$l$b(String text, Object object, Object object2, io.sentry.android.replay.capture.a item, String text2) {
        super(0);
        this.e = text;
        this.i = object;
        this.j = object2;
        this.k = item;
        this.l = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        Object object = this.j;
        io.sentry.android.replay.capture.a item = this.k;
        io.sentry.android.replay.h item2 = item.q();
        if (item2 == null) {
            return;
        }
        String text = this.l;
        String text2 = String.valueOf(object);
        item2.s0(text, text2);
    }
}
