package K2;

/** TabAssistant.kt */
public final class g$f$a extends kotlin.jvm.internal.r implements t7.a {
    public final v2.o e;
    public final K2.g i;
    public final android.webkit.WebView j;

    public g$f$a(v2.o item, K2.g item2, android.webkit.WebView webView) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = webView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        v2.o item = this.e;
        K2.h$c item2 = new K2.h$c(item);
        K2.g item3 = this.i;
        C5.b item4 = K2.g.u(item3);
        item4.e((Object) item2);
        K2.g item5 = this.i;
        C5.b item6 = K2.g.s(item5);
        Object object = item6.a();
        boolean flag = object instanceof K2.h$f;
        if (!flag) {
            K2.g item7 = this.i;
            android.webkit.WebView webView = this.j;
            K2.g.C(item7, item2, webView);
            return;
        }
    }
}
