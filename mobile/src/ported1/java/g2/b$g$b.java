package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.webkit.WebView e;
    public final String i;

    public b$g$b(android.webkit.WebView webView, String text) {
        super(1);
        this.e = webView;
        this.i = text;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        android.webkit.WebView webView = this.e;
        if (webView == null) {
            String text = this.i;
            if (text != null) {
                return text;
            }
            return "";
        }
        String text2 = webView.getUrl();
        if (text2 != null) {
            if (text2 != null) {
                return text2;
            }
            return "";
        }
        String text3 = this.i;
        if (text3 != null) {
            return text3;
        }
        return "";
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
