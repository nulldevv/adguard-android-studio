package f2;

/** R8$$SyntheticClass */
public final class E implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.view.BrowserWebView e;
    public final f2.L i;

    public E(com.adguard.android.ui.view.BrowserWebView browserWebView, f2.L item) {
        this.e = browserWebView;
        this.i = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.view.BrowserWebView browserWebView = this.e;
        f2.L item = this.i;
        f2.L.Z(browserWebView, item, view);
    }
}
