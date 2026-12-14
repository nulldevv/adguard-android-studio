package io.sentry.android.replay.capture;

/** CaptureStrategy.kt */
public final class h$b {
    private h$b() {}

    public static void a(io.sentry.android.replay.capture.h item, io.sentry.android.replay.s item2, int value, io.sentry.protocol.r item3, io.sentry.r2$b item4, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                int value5 = (value2 & 8);
                if (value5 == 0) {
                    item.h(item2, value, item3, item4);
                    return;
                }
                item.h(item2, value, item3, (io.sentry.r2$b) null);
                return;
            }
            io.sentry.protocol.r item5 = new io.sentry.protocol.r();
            int value6 = (value2 & 8);
            if (value6 == 0) {
                item.h(item2, value, item5, item4);
                return;
            }
            item.h(item2, value, item5, (io.sentry.r2$b) null);
            return;
        }
        int value7 = (value2 & 4);
        if (value7 == 0) {
            int value8 = (value2 & 8);
            if (value8 == 0) {
                item.h(item2, 0, item3, item4);
                return;
            }
            item.h(item2, 0, item3, (io.sentry.r2$b) null);
            return;
        }
        io.sentry.protocol.r item6 = new io.sentry.protocol.r();
        int value9 = (value2 & 8);
        if (value9 == 0) {
            item.h(item2, 0, item6, item4);
            return;
        }
        item.h(item2, 0, item6, (io.sentry.r2$b) null);
    }
}
