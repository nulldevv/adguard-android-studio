package lowered.androidx.browser.customtabs;

/** androidx.browser.customtabs.CustomTabsClient$1 */
public final class CustomTabsClient$1 {
    /** Landroid/content/Context; */
    public Object val$applicationContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsClient$1) self).val$applicationContext = arg1;
        ((api.androidx.browser.customtabs.CustomTabsServiceConnection) self).$init();
        return;
    }

    /** onCustomTabsServiceConnected(Landroid/content/ComponentName;Landroidx/browser/customtabs/CustomTabsClient;)V */
    public static void onCustomTabsServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        ((api.androidx.browser.customtabs.CustomTabsClient) arg2).warmup(l0);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsClient$1) self).val$applicationContext;
        ((api.android.content.Context) arg1).unbindService(self);
        return;
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        return;
    }
}
