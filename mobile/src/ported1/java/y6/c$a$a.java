package y6;

/** WebViewYouTubePlayer.kt */
public final class c$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.webkit.WebChromeClient.CustomViewCallback e;

    public c$a$a(android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        super(0);
        this.e = customViewCallback;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.e;
        customViewCallback.onCustomViewHidden();
    }
}
