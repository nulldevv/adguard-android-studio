package io.sentry.android.ndk;

/* JADX INFO: loaded from: classes2.dex */
final class NativeScope implements INativeScope {
    public static native void nativeAddBreadcrumb(String str, String str2, String str3, String str4, String str5, String str6);

    public static native void nativeSetExtra(String str, String str2);

    public static native void nativeSetTag(String str, String str2);

    @Override // io.sentry.android.ndk.INativeScope
    /* JADX INFO: renamed from: a */
    public void mo16990a(String str, String str2) {
        nativeSetExtra(str, str2);
    }

    @Override // io.sentry.android.ndk.INativeScope
    /* JADX INFO: renamed from: b */
    public void mo16991b(String str, String str2) {
        nativeSetTag(str, str2);
    }

    @Override // io.sentry.android.ndk.INativeScope
    /* JADX INFO: renamed from: c */
    public void mo16992c(String str, String str2, String str3, String str4, String str5, String str6) {
        nativeAddBreadcrumb(str, str2, str3, str4, str5, str6);
    }
}
