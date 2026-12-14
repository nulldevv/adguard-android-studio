package androidx.core.os;

/** BuildCompat.kt */
final class BuildCompat$Api30Impl {
    public static final androidx.core.os.BuildCompat$Api30Impl INSTANCE;

    static {
        androidx.core.os.BuildCompat$Api30Impl api30Impl = new androidx.core.os.BuildCompat$Api30Impl();
        INSTANCE = api30Impl;
    }

    private BuildCompat$Api30Impl() {}

    public final int getExtensionVersion(int value) {
        return android.os.ext.SdkExtensions.getExtensionVersion(value);
    }
}
