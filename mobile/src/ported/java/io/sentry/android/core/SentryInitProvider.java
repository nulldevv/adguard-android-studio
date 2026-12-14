package io.sentry.android.core;

/** SentryInitProvider.java */
public final class SentryInitProvider extends io.sentry.android.core.b0 {
    public SentryInitProvider() {
        super();
    }

    public void attachInfo(android.content.Context context, android.content.pm.ProviderInfo providerInfo) {
        Class type = io.sentry.android.core.SentryInitProvider.class;
        String text = type.getName();
        String text2 = providerInfo.authority;
        boolean flag = text.equals((Object) text2);
        if (flag) {
            IllegalStateException illegalStateException = new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
            throw illegalStateException;
        }
        super.attachInfo(context, providerInfo);
    }

    public String getType(android.net.Uri uri) {
        return null;
    }

    public boolean onCreate() {
        io.sentry.android.core.u item = new io.sentry.android.core.u();
        android.content.Context context = this.getContext();
        if (context != null) {
            boolean flag = io.sentry.android.core.j0.c(context, (io.sentry.ILogger) item);
            if (!flag) {
                return true;
            }
            io.sentry.android.core.t0.e(context, (io.sentry.ILogger) item);
            io.sentry.f2 item2 = io.sentry.f2.c();
            item2.a("AutoInit");
            return true;
        }
        io.sentry.h2 item3 = io.sentry.h2.FATAL;
        Object[] array = new Object[0];
        item.c(item3, "App. Context from ContentProvider is null", array);
        return false;
    }

    public void shutdown() {
        io.sentry.r1.k();
    }
}
