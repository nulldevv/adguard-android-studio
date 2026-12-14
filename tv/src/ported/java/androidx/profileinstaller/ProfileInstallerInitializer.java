package androidx.profileinstaller;

/** ProfileInstallerInitializer.java */
public class ProfileInstallerInitializer implements androidx.startup.Initializer {
    private static final int DELAY_MS = 5000;

    public ProfileInstallerInitializer() {}

    public static void a(androidx.profileinstaller.ProfileInstallerInitializer profileInstallerInitializer, android.content.Context context) {
        profileInstallerInitializer.lambda$delayAfterFirstFrame$0(context);
    }

    public static void b(android.content.Context context) {
        androidx.profileinstaller.ProfileInstallerInitializer.lambda$writeInBackground$2(context);
    }

    public static void c(android.content.Context context) {
        androidx.profileinstaller.ProfileInstallerInitializer.lambda$installAfterDelay$1(context);
    }

    private void lambda$delayAfterFirstFrame$0(android.content.Context context) {
        this.installAfterDelay(context);
    }

    private static void lambda$installAfterDelay$1(android.content.Context context) {
        androidx.profileinstaller.ProfileInstallerInitializer.writeInBackground(context);
    }

    private static void lambda$writeInBackground$2(android.content.Context context) {
        androidx.profileinstaller.ProfileInstaller.writeProfile(context);
    }

    private static void writeInBackground(android.content.Context context) {
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        java.util.concurrent.LinkedBlockingQueue linkedBlockingQueue = new java.util.concurrent.LinkedBlockingQueue();
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(0, 1, 0L, timeUnit, (java.util.concurrent.BlockingQueue) linkedBlockingQueue);
        androidx.profileinstaller.g item = new androidx.profileinstaller.g(context);
        ((java.util.concurrent.Executor) threadPoolExecutor).execute((Runnable) item);
    }

    public androidx.profileinstaller.ProfileInstallerInitializer$Result createTyped(android.content.Context context) {
        android.content.Context context2 = context.getApplicationContext();
        this.delayAfterFirstFrame(context2);
        return new androidx.profileinstaller.ProfileInstallerInitializer$Result();
    }

    public Object create(android.content.Context context) {
        androidx.profileinstaller.ProfileInstallerInitializer$Result result = this.createTyped(context);
        return result;
    }

    public void delayAfterFirstFrame(android.content.Context context) {
        androidx.profileinstaller.f item = new androidx.profileinstaller.f(this, context);
        androidx.profileinstaller.ProfileInstallerInitializer$Choreographer16Impl.postFrameCallback((Runnable) item);
    }

    public java.util.List dependencies() {
        return java.util.Collections.emptyList();
    }

    public void installAfterDelay(android.content.Context context) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = androidx.profileinstaller.ProfileInstallerInitializer$Handler28Impl.createAsync(looper);
        java.util.Random random = new java.util.Random();
        int value = Math.max(1000, 1);
        int value2 = random.nextInt(value);
        androidx.profileinstaller.e item = new androidx.profileinstaller.e(context);
        int value3 = (value2 + 5000);
        long value4 = (long) value3;
        handler.postDelayed((Runnable) item, value4);
    }
}
