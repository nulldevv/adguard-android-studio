package androidx.work.impl.utils;

/** ProcessUtils.kt */
final class Api28Impl {
    public static final androidx.work.impl.utils.Api28Impl INSTANCE;

    static {
        androidx.work.impl.utils.Api28Impl api28Impl = new androidx.work.impl.utils.Api28Impl();
        INSTANCE = api28Impl;
    }

    private Api28Impl() {}

    public final String getProcessName() {
        String text = android.app.Application.getProcessName();
        kotlin.jvm.internal.p.f((Object) text, "getProcessName()");
        return text;
    }
}
