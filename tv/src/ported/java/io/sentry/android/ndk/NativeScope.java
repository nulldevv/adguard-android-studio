package io.sentry.android.ndk;

/** NativeScope.java */
final class NativeScope implements io.sentry.android.ndk.b {
    public NativeScope() {}

    public static native void nativeAddBreadcrumb(String text, String text2, String text3, String text4, String text5, String text6);

    public static native void nativeSetExtra(String text, String text2);

    public static native void nativeSetTag(String text, String text2);

    public void a(String text, String text2) {
        io.sentry.android.ndk.NativeScope.nativeSetExtra(text, text2);
    }

    public void b(String text, String text2) {
        io.sentry.android.ndk.NativeScope.nativeSetTag(text, text2);
    }

    public void c(String text, String text2, String text3, String text4, String text5, String text6) {
        io.sentry.android.ndk.NativeScope.nativeAddBreadcrumb(text, text2, text3, text4, text5, text6);
    }
}
