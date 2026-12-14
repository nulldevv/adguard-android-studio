package androidx.profileinstaller;

/** ProfileInstallerInitializer.java */
class ProfileInstallerInitializer$Choreographer16Impl {
    private ProfileInstallerInitializer$Choreographer16Impl() {}

    public static void a(Runnable runnable, long value) {
        androidx.profileinstaller.ProfileInstallerInitializer$Choreographer16Impl.lambda$postFrameCallback$0(runnable, value);
    }

    private static void lambda$postFrameCallback$0(Runnable runnable, long value) {
        runnable.run();
    }

    public static void postFrameCallback(Runnable runnable) {
        android.view.Choreographer choreographer = android.view.Choreographer.getInstance();
        androidx.profileinstaller.h item = new androidx.profileinstaller.h(runnable);
        choreographer.postFrameCallback((android.view.Choreographer.FrameCallback) item);
    }
}
