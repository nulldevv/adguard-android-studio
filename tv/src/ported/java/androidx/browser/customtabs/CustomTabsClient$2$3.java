package androidx.browser.customtabs;

/** CustomTabsClient.java */
class CustomTabsClient$2$3 implements Runnable {
    final androidx.browser.customtabs.CustomTabsClient$2 this$1;
    final android.os.Bundle val$extras;

    public CustomTabsClient$2$3(androidx.browser.customtabs.CustomTabsClient$2 item, android.os.Bundle bundle) {
        this.this$1 = item;
        this.val$extras = bundle;
    }

    public void run() {
        androidx.browser.customtabs.CustomTabsClient$2 item = this.this$1;
        androidx.browser.customtabs.CustomTabsCallback customTabsCallback = item.val$callback;
        android.os.Bundle bundle = this.val$extras;
        customTabsCallback.onMessageChannelReady(bundle);
    }
}
