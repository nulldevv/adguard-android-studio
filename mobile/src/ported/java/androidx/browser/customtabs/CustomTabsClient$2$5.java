package androidx.browser.customtabs;

/** CustomTabsClient.java */
class CustomTabsClient$2$5 implements Runnable {
    final androidx.browser.customtabs.CustomTabsClient$2 this$1;
    final android.os.Bundle val$extras;
    final int val$relation;
    final android.net.Uri val$requestedOrigin;
    final boolean val$result;

    public CustomTabsClient$2$5(androidx.browser.customtabs.CustomTabsClient$2 item, int value, android.net.Uri uri, boolean flag, android.os.Bundle bundle) {
        this.this$1 = item;
        this.val$relation = value;
        this.val$requestedOrigin = uri;
        this.val$result = flag;
        this.val$extras = bundle;
    }

    public void run() {
        androidx.browser.customtabs.CustomTabsClient$2 item = this.this$1;
        androidx.browser.customtabs.CustomTabsCallback customTabsCallback = item.val$callback;
        int value = this.val$relation;
        android.net.Uri uri = this.val$requestedOrigin;
        boolean flag = this.val$result;
        android.os.Bundle bundle = this.val$extras;
        customTabsCallback.onRelationshipValidationResult(value, uri, flag, bundle);
    }
}
