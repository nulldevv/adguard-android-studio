package io.sentry.android.core;

/** AnrIntegrationFactory.java */
public final class H {
    public H() {}

    public static io.sentry.f0 a(android.content.Context context, io.sentry.android.core.T item) {
        int value = item.d();
        if (value < 30) {
            io.sentry.android.core.AnrIntegration anrIntegration = new io.sentry.android.core.AnrIntegration(context);
            return anrIntegration;
        }
        io.sentry.android.core.AnrV2Integration anrV2Integration = new io.sentry.android.core.AnrV2Integration(context);
        return anrV2Integration;
    }
}
