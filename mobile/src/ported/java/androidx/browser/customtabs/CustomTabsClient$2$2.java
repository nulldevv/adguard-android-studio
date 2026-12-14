package androidx.browser.customtabs;

/** CustomTabsClient.java */
class CustomTabsClient$2$2 implements Runnable {
    final androidx.browser.customtabs.CustomTabsClient$2 this$1;
    final android.os.Bundle val$args;
    final String val$callbackName;

    public CustomTabsClient$2$2(androidx.browser.customtabs.CustomTabsClient$2 item, String text, android.os.Bundle bundle) {
        this.this$1 = item;
        this.val$callbackName = text;
        this.val$args = bundle;
    }

    public void run() {
        androidx.browser.customtabs.CustomTabsClient$2 item = this.this$1;
        androidx.browser.customtabs.CustomTabsCallback customTabsCallback = item.val$callback;
        String text = this.val$callbackName;
        android.os.Bundle bundle = this.val$args;
        customTabsCallback.extraCallback(text, bundle);
    }
}
