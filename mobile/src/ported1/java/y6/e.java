package y6;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final android.webkit.WebView e;
    public final String i;
    public final java.util.List j;

    public e(android.webkit.WebView webView, String text, java.util.List list) {
        this.e = webView;
        this.i = text;
        this.j = list;
    }

    public final void run() {
        android.webkit.WebView webView = this.e;
        String text = this.i;
        java.util.List list = this.j;
        y6.f.i(webView, text, list);
    }
}
