package androidx.browser.browseractions;

/** BrowserActionsFallbackMenuUi.java */
class BrowserActionsFallbackMenuUi$2 implements android.content.DialogInterface.OnShowListener {
    final androidx.browser.browseractions.BrowserActionsFallbackMenuUi this$0;
    final android.view.View val$view;

    public BrowserActionsFallbackMenuUi$2(androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi, android.view.View view) {
        this.this$0 = browserActionsFallbackMenuUi;
        this.val$view = view;
    }

    public void onShow(android.content.DialogInterface dialogInterface) {
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi = this.this$0;
        androidx.browser.browseractions.BrowserActionsFallbackMenuUi$BrowserActionsFallMenuUiListener browserActionsFallMenuUiListener = browserActionsFallbackMenuUi.mMenuUiListener;
        if (browserActionsFallMenuUiListener != null) {
            android.view.View view = this.val$view;
            browserActionsFallMenuUiListener.onMenuShown(view);
            return;
        }
        io.sentry.android.core.w0.d("BrowserActionskMenuUi", "Cannot trigger menu item listener, it is null");
    }
}
