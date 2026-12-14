package androidx.browser.customtabs;

/** CustomTabsClient.java */
class CustomTabsClient$2$1 implements Runnable {
    final androidx.browser.customtabs.CustomTabsClient$2 this$1;
    final android.os.Bundle val$extras;
    final int val$navigationEvent;

    public CustomTabsClient$2$1(androidx.browser.customtabs.CustomTabsClient$2 item, int value, android.os.Bundle bundle) {
        this.this$1 = item;
        this.val$navigationEvent = value;
        this.val$extras = bundle;
    }

    public void run() {
        androidx.browser.customtabs.CustomTabsClient$2 item = this.this$1;
        androidx.browser.customtabs.CustomTabsCallback customTabsCallback = item.val$callback;
        int value = this.val$navigationEvent;
        android.os.Bundle bundle = this.val$extras;
        customTabsCallback.onNavigationEvent(value, bundle);
    }
}
