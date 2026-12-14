package androidx.browser.browseractions;

/** BrowserActionsFallbackMenuUi.java */
class BrowserActionsFallbackMenuUi$3 implements android.view.View.OnClickListener {
    final androidx.browser.browseractions.BrowserActionsFallbackMenuUi this$0;
    final android.widget.TextView val$urlTextView;

    public BrowserActionsFallbackMenuUi$3(androidx.browser.browseractions.BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi, android.widget.TextView textView) {
        this.this$0 = browserActionsFallbackMenuUi;
        this.val$urlTextView = textView;
    }

    public void onClick(android.view.View view) {
        android.widget.TextView textView = this.val$urlTextView;
        int value = androidx.core.widget.TextViewCompat.getMaxLines(textView);
        if (value != 0x7fffffff) {
            android.widget.TextView textView2 = this.val$urlTextView;
            textView2.setMaxLines(0x7fffffff);
            android.widget.TextView textView3 = this.val$urlTextView;
            textView3.setEllipsize((android.text.TextUtils.TruncateAt) null);
            return;
        }
        android.widget.TextView textView4 = this.val$urlTextView;
        textView4.setMaxLines(1);
        android.widget.TextView textView5 = this.val$urlTextView;
        android.text.TextUtils.TruncateAt truncateAt = android.text.TextUtils.TruncateAt.END;
        textView5.setEllipsize(truncateAt);
    }
}
