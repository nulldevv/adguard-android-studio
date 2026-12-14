package io.sentry.android.ndk;

/** DebugImagesLoader.java */
public final class a implements io.sentry.android.core.e0 {
    public static final Object c;
    public final io.sentry.q2 a;
    public final io.sentry.android.ndk.NativeModuleListLoader b;

    static {
        Object object = new Object();
        c = object;
    }

    public a(io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions, io.sentry.android.ndk.NativeModuleListLoader nativeModuleListLoader) {
        Object object = io.sentry.util.p.c((Object) sentryAndroidOptions, "The SentryAndroidOptions is required.");
        io.sentry.q2 item = (io.sentry.q2) object;
        this.a = item;
        Object object2 = io.sentry.util.p.c((Object) nativeModuleListLoader, "The NativeModuleListLoader is required.");
        io.sentry.android.ndk.NativeModuleListLoader nativeModuleListLoader2 = (io.sentry.android.ndk.NativeModuleListLoader) object2;
        this.b = nativeModuleListLoader2;
    }
}
