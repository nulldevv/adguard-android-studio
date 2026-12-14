package f2;

/** R8$$SyntheticClass */
public final class F implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.view.BrowserWebView e;
    public final android.widget.ImageView i;

    public F(com.adguard.android.ui.view.BrowserWebView browserWebView, android.widget.ImageView imageView) {
        this.e = browserWebView;
        this.i = imageView;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.view.BrowserWebView browserWebView = this.e;
        android.widget.ImageView imageView = this.i;
        f2.L.c0(browserWebView, imageView, view);
    }
}
