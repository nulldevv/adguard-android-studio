package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;

/** CustomTabsClient.java */
class CustomTabsClient$1 extends CustomTabsServiceConnection {
    final Context val$applicationContext;

    public CustomTabsClient$1(Context val$applicationContext) {
        this.val$applicationContext = val$applicationContext;
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        customTabsClient.warmup(0L);
        this.val$applicationContext.unbindService(this);
    }

    public void onServiceDisconnected(ComponentName componentName) {
    }
}
