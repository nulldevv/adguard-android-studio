package androidx.browser.customtabs;

/** CustomTabsServiceConnection.java */
public abstract class CustomTabsServiceConnection implements android.content.ServiceConnection {
    private android.content.Context mApplicationContext;

    public CustomTabsServiceConnection() {}

    public android.content.Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(android.content.ComponentName componentName, androidx.browser.customtabs.CustomTabsClient customTabsClient);

    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        android.content.Context context = this.mApplicationContext;
        if (context == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
            throw illegalStateException;
        }
        android.support.customtabs.b item = android.support.customtabs.b$a.asInterface(iBinder);
        android.content.Context context2 = this.mApplicationContext;
        androidx.browser.customtabs.CustomTabsServiceConnection$1 item2 = new androidx.browser.customtabs.CustomTabsServiceConnection$1(this, item, componentName, context2);
        this.onCustomTabsServiceConnected(componentName, (androidx.browser.customtabs.CustomTabsClient) item2);
    }

    public void setApplicationContext(android.content.Context context) {
        this.mApplicationContext = context;
    }
}
