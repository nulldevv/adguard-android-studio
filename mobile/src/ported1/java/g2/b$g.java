package g2;
import y4.d$c;
import v2.p$g$a;
import v2.p$g;
import i5.d;
import g2.t;
import g2.b$g$d;
import g2.b$g$c;
import g2.b$g$b;
import g2.b$g$a;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.graphics.drawable.Drawable e;
    public final android.webkit.WebView i;
    public final String j;
    public final kotlin.jvm.functions.Function1 k;

    public b$g(android.graphics.drawable.Drawable drawable, android.webkit.WebView webView, String text, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = drawable;
        this.i = webView;
        this.j = text;
        this.k = function1;
    }

    public static void a(kotlin.jvm.internal.D item, kotlin.jvm.functions.Function1 function1, y4.b item2) {
        g2.b$g.c(item, function1, item2);
    }

    public static final void c(kotlin.jvm.internal.D item, kotlin.jvm.functions.Function1 function1, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) function1, "$handler");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (flag) {
            return;
        }
        p$g$a item2 = p$g.c;
        p$g item3 = item2.a();
        function1.invoke((Object) item3);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item4 = new kotlin.jvm.internal.G();
        int value = g.u2;
        android.graphics.drawable.Drawable drawable = this.e;
        b$g$a item5 = new b$g$a(drawable);
        item.D(value, (kotlin.jvm.functions.Function1) item5);
        d item6 = ((a) item).v();
        int value2 = l.Us;
        item6.h(value2);
        f item7 = ((a) item).o();
        android.webkit.WebView webView = this.i;
        String text = this.j;
        b$g$b item8 = new b$g$b(webView, text);
        item7.i((kotlin.jvm.functions.Function1) item8);
        int value3 = g.G;
        b$g$c item9 = new b$g$c(item3, item4);
        item.C(value3, (kotlin.jvm.functions.Function1) item9);
        kotlin.jvm.functions.Function1 function1 = this.k;
        b$g$d item10 = new b$g$d(function1, item3, item4, item2);
        item.A((kotlin.jvm.functions.Function1) item10);
        kotlin.jvm.functions.Function1 function12 = this.k;
        t item11 = new t(item2, function12);
        ((a) item).w((d$c) item11);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
