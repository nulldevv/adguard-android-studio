package androidx.browser.customtabs;

/** CustomTabsClient.java */
class CustomTabsClient$2$4 implements Runnable {
    final androidx.browser.customtabs.CustomTabsClient$2 this$1;
    final android.os.Bundle val$extras;
    final String val$message;

    public CustomTabsClient$2$4(androidx.browser.customtabs.CustomTabsClient$2 item, String text, android.os.Bundle bundle) {
        this.this$1 = item;
        this.val$message = text;
        this.val$extras = bundle;
    }

    public void run() {
        androidx.browser.customtabs.CustomTabsClient$2 item = this.this$1;
        androidx.browser.customtabs.CustomTabsCallback customTabsCallback = item.val$callback;
        String text = this.val$message;
        android.os.Bundle bundle = this.val$extras;
        customTabsCallback.onPostMessage(text, bundle);
    }
}
