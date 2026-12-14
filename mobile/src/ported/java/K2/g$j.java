package K2;

/** TabAssistant.kt */
public final class g$j extends kotlin.jvm.internal.r implements t7.a {
    public final K2.g e;
    public final android.webkit.WebView i;
    public final boolean j;

    public g$j(K2.g item, android.webkit.WebView webView, boolean flag) {
        super(0);
        this.e = item;
        this.i = webView;
        this.j = flag;
    }

    public final C5.b a() {
        K2.g item = this.e;
        v2.c item2 = K2.g.r(item);
        K2.g item3 = this.e;
        String text = K2.g.x(item3);
        android.webkit.WebView webView = this.i;
        boolean flag = this.j;
        String text2 = item2.l(text, webView, flag);
        return new C5.b((Object) text2);
    }

    public Object invoke() {
        C5.b item = this.a();
        return item;
    }
}
