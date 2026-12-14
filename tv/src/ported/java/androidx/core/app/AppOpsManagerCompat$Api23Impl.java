package androidx.core.app;

/** AppOpsManagerCompat.java */
class AppOpsManagerCompat$Api23Impl {
    private AppOpsManagerCompat$Api23Impl() {}

    public static Object getSystemService(android.content.Context context, Class type) {
        return context.getSystemService(type);
    }

    public static int noteProxyOp(android.app.AppOpsManager appOpsManager, String text, String text2) {
        return appOpsManager.noteProxyOp(text, text2);
    }

    public static int noteProxyOpNoThrow(android.app.AppOpsManager appOpsManager, String text, String text2) {
        return appOpsManager.noteProxyOpNoThrow(text, text2);
    }

    public static String permissionToOp(String text) {
        return android.app.AppOpsManager.permissionToOp(text);
    }
}
