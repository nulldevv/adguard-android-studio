package H5;

/** WebViewYouTubePlayer.kt */
public final class c$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final android.webkit.WebChromeClient.CustomViewCallback e;

    public c$a$a(android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        super(0);
        this.e = customViewCallback;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.e;
        customViewCallback.onCustomViewHidden();
    }
}
