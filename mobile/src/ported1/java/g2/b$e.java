package g2;
import y4.d$c;
import i5.d;
import g2.k;
import g2.b$e$d;
import g2.b$e$c;
import g2.b$e$b;
import g2.b$e$a;
import e7.E;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;
    public final String i;
    public final android.webkit.WebView j;
    public final String k;
    public final android.webkit.JsResult l;

    public b$e(android.graphics.drawable.Drawable drawable, String text, android.webkit.WebView webView, String text2, android.webkit.JsResult jsResult) {
        super(1);
        this.e = drawable;
        this.i = text;
        this.j = webView;
        this.k = text2;
        this.l = jsResult;
    }

    public static void a(kotlin.jvm.internal.D item, android.webkit.JsResult jsResult, y4.b item2) {
        g2.b$e.c(item, jsResult, item2);
    }

    private static final void c(kotlin.jvm.internal.D item, android.webkit.JsResult jsResult, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (flag) {
            return;
        }
        if (jsResult == null) {
            return;
        }
        jsResult.cancel();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        int value = g.u2;
        android.graphics.drawable.Drawable drawable = this.e;
        b$e$a item3 = new b$e$a(drawable);
        item.D(value, (kotlin.jvm.functions.Function1) item3);
        d item4 = ((a) item).v();
        String text = this.i;
        android.webkit.WebView webView = this.j;
        b$e$b item5 = new b$e$b(text, webView);
        item4.j((kotlin.jvm.functions.Function1) item5);
        f item6 = ((a) item).o();
        String text2 = this.k;
        b$e$c item7 = new b$e$c(text2);
        item6.i((kotlin.jvm.functions.Function1) item7);
        android.webkit.JsResult jsResult = this.l;
        b$e$d item8 = new b$e$d(jsResult, item2);
        item.A((kotlin.jvm.functions.Function1) item8);
        android.webkit.JsResult jsResult2 = this.l;
        k item9 = new k(item2, jsResult2);
        ((a) item).w((d$c) item9);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
