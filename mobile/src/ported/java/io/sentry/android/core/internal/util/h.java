package io.sentry.android.core.internal.util;

/** DeviceOrientations.java */
public final class h {
    private h() {}

    public static io.sentry.protocol.e$b a(int value) {
        if (value == 1) {
            return io.sentry.protocol.e$b.PORTRAIT;
        }
        if (value == 2) {
            return io.sentry.protocol.e$b.LANDSCAPE;
        }
        return null;
    }
}
