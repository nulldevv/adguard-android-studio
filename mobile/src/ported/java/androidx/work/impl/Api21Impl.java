package androidx.work.impl;

/** WorkDatabasePathHelper.kt */
public final class Api21Impl {
    public static final androidx.work.impl.Api21Impl INSTANCE;

    static {
        androidx.work.impl.Api21Impl api21Impl = new androidx.work.impl.Api21Impl();
        INSTANCE = api21Impl;
    }

    private Api21Impl() {}

    public final java.io.File getNoBackupFilesDir(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        java.io.File file = context.getNoBackupFilesDir();
        kotlin.jvm.internal.p.f((Object) file, "context.noBackupFilesDir");
        return file;
    }
}
