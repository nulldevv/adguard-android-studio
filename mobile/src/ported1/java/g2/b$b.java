package g2;
import y4.d$c;
import i5.d;
import g2.e;
import g2.b$b$d;
import g2.b$b$c;
import g2.b$b$b;
import g2.b$b$a;
import e7.E;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;
    public final String i;
    public final android.webkit.WebView j;
    public final String k;
    public final android.webkit.JsResult l;

    public b$b(android.graphics.drawable.Drawable drawable, String text, android.webkit.WebView webView, String text2, android.webkit.JsResult jsResult) {
        super(1);
        this.e = drawable;
        this.i = text;
        this.j = webView;
        this.k = text2;
        this.l = jsResult;
    }

    public static void a(android.webkit.JsResult jsResult, y4.b item) {
        g2.b$b.c(jsResult, item);
    }

    public static final void c(android.webkit.JsResult jsResult, y4.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        if (jsResult == null) {
            return;
        }
        jsResult.confirm();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        int value = g.u2;
        android.graphics.drawable.Drawable drawable = this.e;
        b$b$a item2 = new b$b$a(drawable);
        item.D(value, (kotlin.jvm.functions.Function1) item2);
        d item3 = ((a) item).v();
        String text = this.i;
        android.webkit.WebView webView = this.j;
        b$b$b item4 = new b$b$b(text, webView);
        item3.j((kotlin.jvm.functions.Function1) item4);
        f item5 = ((a) item).o();
        String text2 = this.k;
        b$b$c item6 = new b$b$c(text2);
        item5.i((kotlin.jvm.functions.Function1) item6);
        b$b$d item7 = b$b$d.e;
        item.A((kotlin.jvm.functions.Function1) item7);
        android.webkit.JsResult jsResult = this.l;
        e item8 = new e(jsResult);
        ((a) item).w((d$c) item8);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
