package androidx.browser.browseractions;

/** BrowserActionsFallbackMenuUi.java */
class BrowserActionsFallbackMenuUi$1 implements Runnable {
    final androidx.browser.browseractions.BrowserActionsFallbackMenuUi this$0;

    public BrowserActionsFallbackMenuUi$1(androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi) {
        this.this$0 = browserActionsFallbackMenuUi;
    }

    public void run() {
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi = this.this$0;
        android.content.Context context = browserActionsFallbackMenuUi.mContext;
        Object object = context.getSystemService("clipboard");
        android.content.ClipboardManager clipboardManager = (android.content.ClipboardManager) object;
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi2 = this.this$0;
        android.net.Uri uri = browserActionsFallbackMenuUi2.mUri;
        String text = uri.toString();
        android.content.ClipData clipData = android.content.ClipData.newPlainText((CharSequence) "url", (CharSequence) text);
        clipboardManager.setPrimaryClip(clipData);
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi3 = this.this$0;
        android.content.Context context2 = browserActionsFallbackMenuUi3.mContext;
        int value = androidx.browser.R.string.copy_toast_msg;
        String text2 = context2.getString(value);
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi4 = this.this$0;
        android.content.Context context3 = browserActionsFallbackMenuUi4.mContext;
        android.widget.Toast toast = android.widget.Toast.makeText(context3, (CharSequence) text2, 0);
        toast.show();
    }
}
