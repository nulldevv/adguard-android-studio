package androidx.core.app;

/** AppOpsManagerCompat.java */
class AppOpsManagerCompat$Api29Impl {
    private AppOpsManagerCompat$Api29Impl() {}

    public static int checkOpNoThrow(android.app.AppOpsManager appOpsManager, String text, int value, String text2) {
        if (appOpsManager != null) {
            return appOpsManager.checkOpNoThrow(text, value, text2);
        }
        return 1;
    }

    public static String getOpPackageName(android.content.Context context) {
        return context.getOpPackageName();
    }

    public static android.app.AppOpsManager getSystemService(android.content.Context context) {
        Class type = android.app.AppOpsManager.class;
        Object object = context.getSystemService(type);
        return (android.app.AppOpsManager) object;
    }
}
