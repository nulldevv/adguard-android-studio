package androidx.core.app;

/** AppOpsManagerCompat.java */
public final class AppOpsManagerCompat {
    public static final int MODE_ALLOWED = 0;
    public static final int MODE_DEFAULT = 3;
    public static final int MODE_ERRORED = 2;
    public static final int MODE_IGNORED = 1;

    private AppOpsManagerCompat() {}

    public static int checkOrNoteProxyOp(android.content.Context context, int value, String text, String text2) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 29) {
            return androidx.core.app.AppOpsManagerCompat.noteProxyOpNoThrow(context, text, text2);
        }
        android.app.AppOpsManager appOpsManager = androidx.core.app.AppOpsManagerCompat$Api29Impl.getSystemService(context);
        int value3 = android.os.Binder.getCallingUid();
        int value4 = androidx.core.app.AppOpsManagerCompat$Api29Impl.checkOpNoThrow(appOpsManager, text, value3, text2);
        if (value4 == 0) {
            String text3 = androidx.core.app.AppOpsManagerCompat$Api29Impl.getOpPackageName(context);
            return androidx.core.app.AppOpsManagerCompat$Api29Impl.checkOpNoThrow(appOpsManager, text, value, text3);
        }
        return value4;
    }

    public static int noteOp(android.content.Context context, String text, int value, String text2) {
        Object object = context.getSystemService("appops");
        android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) object;
        return appOpsManager.noteOp(text, value, text2);
    }

    public static int noteOpNoThrow(android.content.Context context, String text, int value, String text2) {
        Object object = context.getSystemService("appops");
        android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) object;
        return appOpsManager.noteOpNoThrow(text, value, text2);
    }

    public static int noteProxyOp(android.content.Context context, String text, String text2) {
        Class type = android.app.AppOpsManager.class;
        Object object = androidx.core.app.AppOpsManagerCompat$Api23Impl.getSystemService(context, type);
        android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) object;
        return androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp(appOpsManager, text, text2);
    }

    public static int noteProxyOpNoThrow(android.content.Context context, String text, String text2) {
        Class type = android.app.AppOpsManager.class;
        Object object = androidx.core.app.AppOpsManagerCompat$Api23Impl.getSystemService(context, type);
        android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) object;
        return androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOpNoThrow(appOpsManager, text, text2);
    }

    public static String permissionToOp(String text) {
        return androidx.core.app.AppOpsManagerCompat$Api23Impl.permissionToOp(text);
    }
}
