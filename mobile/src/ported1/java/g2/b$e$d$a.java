package g2;
import y4.d$b;
import y4.b;
import i5.d;
import g2.m;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$e$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.webkit.JsResult e;
    public final kotlin.jvm.internal.D i;

    public b$e$d$a(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item) {
        super(1);
        this.e = jsResult;
        this.i = item;
    }

    public static void a(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, b item2, j item3) {
        g2.b$e$d$a.c(jsResult, item, item2, item3);
    }

    public static final void c(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        if (jsResult == null) {
            item.e = true;
            ((y4.d) dialog).dismiss();
            return;
        }
        jsResult.confirm();
        item.e = true;
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.yf;
        item2.h(value);
        android.webkit.JsResult jsResult = this.e;
        kotlin.jvm.internal.D item3 = this.i;
        m item4 = new m(jsResult, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
