package io.sentry.android.core.internal.gestures;

/** SentryGestureListener.java */
public final class g$c {
    public io.sentry.android.core.internal.gestures.g$b a;
    public io.sentry.internal.gestures.b b;
    public float c;
    public float d;

    public g$c() {
        io.sentry.android.core.internal.gestures.g$b item = io.sentry.android.core.internal.gestures.g$b.Unknown;
        this.a = item;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    public g$c(io.sentry.android.core.internal.gestures.g$a item) {
        this();
    }

    public static io.sentry.internal.gestures.b a(io.sentry.android.core.internal.gestures.g$c item) {
        return item.b;
    }

    public static io.sentry.android.core.internal.gestures.g$b b(io.sentry.android.core.internal.gestures.g$c item) {
        return item.a;
    }

    public static io.sentry.android.core.internal.gestures.g$b c(io.sentry.android.core.internal.gestures.g$c item, io.sentry.android.core.internal.gestures.g$b item2) {
        item.a = item2;
        return item2;
    }

    public static String d(io.sentry.android.core.internal.gestures.g$c item, android.view.MotionEvent motionEvent) {
        return item.i(motionEvent);
    }

    public static void e(io.sentry.android.core.internal.gestures.g$c item) {
        item.j();
    }

    public static float f(io.sentry.android.core.internal.gestures.g$c item, float value) {
        item.c = value;
        return value;
    }

    public static float g(io.sentry.android.core.internal.gestures.g$c item, float value) {
        item.d = value;
        return value;
    }

    public static void h(io.sentry.android.core.internal.gestures.g$c item, io.sentry.internal.gestures.b item2) {
        item.k(item2);
    }

    public final String i(android.view.MotionEvent motionEvent) {
        float value = motionEvent.getX();
        float value2 = this.c;
        float value3 = (value - value2);
        float value4 = motionEvent.getY();
        float value5 = this.d;
        float value6 = (value4 - value5);
        float value7 = Math.abs(value3);
        float value8 = Math.abs(value6);
        int value9 = (value7 == value8 ? 0 : value7 > value8 ? 1 : -1);
        if (value9 <= 0) {
            int value10 = (value6 == 0.0f ? 0 : value6 > 0.0f ? 1 : -1);
            if (value10 <= 0) {
                return "up";
            }
            return "down";
        }
        int value11 = (value3 == 0.0f ? 0 : value3 > 0.0f ? 1 : -1);
        if (value11 <= 0) {
            return "left";
        }
        return "right";
    }

    public final void j() {
        this.b = null;
        io.sentry.android.core.internal.gestures.g$b item = io.sentry.android.core.internal.gestures.g$b.Unknown;
        this.a = item;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    public final void k(io.sentry.internal.gestures.b item) {
        this.b = item;
    }
}
