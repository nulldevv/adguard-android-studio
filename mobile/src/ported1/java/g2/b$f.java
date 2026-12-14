package g2;
import y4.d$c;
import i5.d;
import g2.o;
import g2.b$f$e;
import g2.b$f$d;
import g2.b$f$c;
import g2.b$f$b;
import g2.b$f$a;
import e7.E;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;
    public final String i;
    public final android.webkit.WebView j;
    public final String k;
    public final String l;
    public final android.webkit.JsPromptResult m;

    public b$f(android.graphics.drawable.Drawable drawable, String text, android.webkit.WebView webView, String text2, String text3, android.webkit.JsPromptResult jsPromptResult) {
        super(1);
        this.e = drawable;
        this.i = text;
        this.j = webView;
        this.k = text2;
        this.l = text3;
        this.m = jsPromptResult;
    }

    public static void a(kotlin.jvm.internal.D item, android.webkit.JsPromptResult jsPromptResult, y4.b item2) {
        g2.b$f.c(item, jsPromptResult, item2);
    }

    public static final void c(kotlin.jvm.internal.D item, android.webkit.JsPromptResult jsPromptResult, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (flag) {
            return;
        }
        if (jsPromptResult == null) {
            return;
        }
        ((android.webkit.JsResult) jsPromptResult).cancel();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        item2.e = "";
        kotlin.jvm.internal.D item3 = new kotlin.jvm.internal.D();
        int value = g.u2;
        android.graphics.drawable.Drawable drawable = this.e;
        b$f$a item4 = new b$f$a(drawable);
        item.D(value, (kotlin.jvm.functions.Function1) item4);
        d item5 = ((a) item).v();
        String text = this.i;
        android.webkit.WebView webView = this.j;
        b$f$b item6 = new b$f$b(text, webView);
        item5.j((kotlin.jvm.functions.Function1) item6);
        f item7 = ((a) item).o();
        String text2 = this.k;
        b$f$c item8 = new b$f$c(text2);
        item7.i((kotlin.jvm.functions.Function1) item8);
        int value2 = g.D;
        String text3 = this.l;
        b$f$d item9 = new b$f$d(text3, item2);
        item.C(value2, (kotlin.jvm.functions.Function1) item9);
        android.webkit.JsPromptResult jsPromptResult = this.m;
        b$f$e item10 = new b$f$e(jsPromptResult, item2, item3);
        item.A((kotlin.jvm.functions.Function1) item10);
        android.webkit.JsPromptResult jsPromptResult2 = this.m;
        o item11 = new o(item3, jsPromptResult2);
        ((a) item).w((d$c) item11);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
