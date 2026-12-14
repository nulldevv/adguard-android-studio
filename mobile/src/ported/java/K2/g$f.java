package K2;

/** TabAssistant.kt */
public final class g$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final K2.g e;

    public g$f(K2.g item) {
        super(2);
        this.e = item;
    }

    public final void a(v2.o progress, android.webkit.WebView webView) {
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        K2.g item = this.e;
        m3.L item2 = ((K2.d) item).g();
        K2.g item3 = this.e;
        K2.g$f$a item4 = new K2.g$f$a(progress, item3, webView);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object, Object object2) {
        v2.o item = (v2.o) object;
        android.webkit.WebView webView = (android.webkit.WebView) object2;
        this.a(item, webView);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
