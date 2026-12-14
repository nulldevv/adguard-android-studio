package v2;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final android.webkit.WebView e;
    public final v2.g i;

    public f(android.webkit.WebView webView, v2.g item) {
        this.e = webView;
        this.i = item;
    }

    public final void run() {
        android.webkit.WebView webView = this.e;
        v2.g item = this.i;
        v2.g.K(webView, item);
    }
}
