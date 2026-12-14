package androidx.browser.customtabs;

/** TrustedWebUtils.java */
public class TrustedWebUtils {
    public static final String ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA = "android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA";
    public static final String EXTRA_LAUNCH_AS_TRUSTED_WEB_ACTIVITY = "android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY";

    private TrustedWebUtils() {}

    public static boolean areSplashScreensSupported(android.content.Context context, String text, String text2) {
        android.content.Intent intent = new android.content.Intent();
        android.content.Intent intent2 = intent.setAction("android.support.customtabs.action.CustomTabsService");
        android.content.Intent intent3 = intent2.setPackage(text);
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        android.content.pm.ResolveInfo resolveInfo = packageManager.resolveService(intent3, 64);
        if (resolveInfo == null) {
            return false;
        }
        android.content.IntentFilter intentFilter = resolveInfo.filter;
        if (intentFilter != null) {
            return intentFilter.hasCategory(text2);
        }
        return false;
    }

    public static void launchAsTrustedWebActivity(android.content.Context context, androidx.browser.customtabs.CustomTabsIntent customTabsIntent, android.net.Uri uri) {
        android.content.Intent intent = customTabsIntent.intent;
        android.os.Bundle bundle = intent.getExtras();
        android.os.IBinder iBinder = androidx.core.app.BundleCompat.getBinder(bundle, "android.support.customtabs.extra.SESSION");
        if (iBinder == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Given CustomTabsIntent should be associated with a valid CustomTabsSession");
            throw illegalArgumentException;
        }
        android.content.Intent intent2 = customTabsIntent.intent;
        intent2.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
        customTabsIntent.launchUrl(context, uri);
    }

    public static void launchBrowserSiteSettings(android.content.Context context, androidx.browser.customtabs.CustomTabsSession customTabsSession, android.net.Uri uri) {
        android.content.Intent intent = new android.content.Intent("android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA");
        android.content.ComponentName componentName = customTabsSession.getComponentName();
        String text = componentName.getPackageName();
        intent.setPackage(text);
        intent.setData(uri);
        android.os.Bundle bundle = new android.os.Bundle();
        android.os.IBinder iBinder = customTabsSession.getBinder();
        androidx.core.app.BundleCompat.putBinder(bundle, "android.support.customtabs.extra.SESSION", iBinder);
        intent.putExtras(bundle);
        android.app.PendingIntent pendingIntent = customTabsSession.getId();
        if (pendingIntent == null) {
            context.startActivity(intent);
            return;
        }
        intent.putExtra("android.support.customtabs.extra.SESSION_ID", (android.os.Parcelable) pendingIntent);
        context.startActivity(intent);
    }

    public static boolean transferSplashImage(android.content.Context context, java.io.File file, String text, String text2, androidx.browser.customtabs.CustomTabsSession customTabsSession) {
        android.net.Uri uri = androidx.core.content.FileProvider.getUriForFile(context, text, file);
        context.grantUriPermission(text2, uri, 1);
        return customTabsSession.receiveFile(uri, 1, (android.os.Bundle) null);
    }
}
