package io.sentry.android.core.cache;

/** R8$$SyntheticClass */
public final class a implements io.sentry.util.j$a {
    public final io.sentry.android.core.cache.b a;
    public final io.sentry.android.core.SentryAndroidOptions b;

    public a(io.sentry.android.core.cache.b item, io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions) {
        this.a = item;
        this.b = sentryAndroidOptions;
    }

    public final void accept(Object object) {
        io.sentry.android.core.cache.b item = this.a;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.b;
        io.sentry.android.core.AnrV2Integration$b item2 = (io.sentry.android.core.AnrV2Integration$b) object;
        io.sentry.android.core.cache.b.K(item, sentryAndroidOptions, item2);
    }
}
