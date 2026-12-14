package v2;

/** BrowserEngine.kt */
public final class c$e extends kotlin.jvm.internal.r implements t7.p {
    public final kotlin.jvm.functions.Function2 e;

    public c$e(kotlin.jvm.functions.Function2 function2) {
        super(4);
        this.e = function2;
    }

    public final void a(android.webkit.WebView webView, int value, String text, String text2) {
        if (value >= 100) {
            kotlin.jvm.functions.Function2 function2 = this.e;
            String text3 = String.valueOf((Object) text);
            v2.o$b item = new v2.o$b(text3, text2);
            function2.invoke((Object) item, (Object) webView);
            return;
        }
        kotlin.jvm.functions.Function2 function22 = this.e;
        String text4 = String.valueOf((Object) text);
        v2.o$a item2 = new v2.o$a(text4, text2, value);
        function22.invoke((Object) item2, (Object) webView);
    }

    public Object invoke(Object object, Object object2, Object object3, Object object4) {
        android.webkit.WebView webView = (android.webkit.WebView) object;
        Number number = (Number) object2;
        int value = number.intValue();
        String text = (String) object3;
        String text2 = (String) object4;
        this.a(webView, value, text, text2);
        e7.E item = e7.E.a;
        return item;
    }
}
