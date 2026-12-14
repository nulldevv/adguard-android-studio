package androidx.core.content;

/** IntentCompat.java */
public final class IntentCompat {
    public static final String ACTION_CREATE_REMINDER = "android.intent.action.CREATE_REMINDER";
    public static final String CATEGORY_LEANBACK_LAUNCHER = "android.intent.category.LEANBACK_LAUNCHER";
    public static final String EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT";
    public static final String EXTRA_START_PLAYBACK = "android.intent.extra.START_PLAYBACK";
    public static final String EXTRA_TIME = "android.intent.extra.TIME";

    private IntentCompat() {}

    public static android.content.Intent createManageUnusedAppRestrictionsIntent(android.content.Context context, String text) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        boolean flag = androidx.core.content.PackageManagerCompat.areUnusedAppRestrictionsAvailable(packageManager);
        if (!flag) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Unused App Restriction features are not available on this device");
            throw unsupportedOperationException;
        }
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            android.content.Intent intent = new android.content.Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS");
            android.net.Uri uri = android.net.Uri.fromParts("package", text, (String) null);
            android.content.Intent intent2 = intent.setData(uri);
            if (value < 30) {
                android.content.pm.PackageManager packageManager2 = context.getPackageManager();
                String text2 = androidx.core.content.PackageManagerCompat.getPermissionRevocationVerifierApp(packageManager2);
                Object object = androidx.core.util.Preconditions.checkNotNull((Object) text2);
                String text3 = (String) object;
                return intent2.setPackage(text3);
            }
            return intent2;
        }
        android.content.Intent intent3 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        android.net.Uri uri2 = android.net.Uri.fromParts("package", text, (String) null);
        return intent3.setData(uri2);
    }

    public static android.os.Parcelable[] getParcelableArrayExtra(android.content.Intent intent, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return intent.getParcelableArrayExtra(text);
        }
        Object[] array = androidx.core.content.IntentCompat$Api33Impl.getParcelableArrayExtra(intent, text, type);
        return (android.os.Parcelable[]) array;
    }

    public static java.util.ArrayList getParcelableArrayListExtra(android.content.Intent intent, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return intent.getParcelableArrayListExtra(text);
        }
        return androidx.core.content.IntentCompat$Api33Impl.getParcelableArrayListExtra(intent, text, type);
    }

    public static Object getParcelableExtra(android.content.Intent intent, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            android.os.Parcelable parcelable = intent.getParcelableExtra(text);
            boolean flag = type.isInstance((Object) parcelable);
            if (!flag) {
                return null;
            }
            return parcelable;
        }
        return androidx.core.content.IntentCompat$Api33Impl.getParcelableExtra(intent, text, type);
    }

    public static java.io.Serializable getSerializableExtra(android.content.Intent intent, String text, Class type) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            java.io.Serializable serializable = intent.getSerializableExtra(text);
            boolean flag = type.isInstance((Object) serializable);
            if (!flag) {
                return null;
            }
            return serializable;
        }
        return androidx.core.content.IntentCompat$Api33Impl.getSerializableExtra(intent, text, type);
    }

    public static android.content.Intent makeMainSelectorActivity(String text, String text2) {
        return android.content.Intent.makeMainSelectorActivity(text, text2);
    }
}
