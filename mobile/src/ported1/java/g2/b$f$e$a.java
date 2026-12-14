package g2;
import y4.d$b;
import y4.b;
import i5.d;
import g2.r;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$f$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.webkit.JsPromptResult e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.D j;

    public b$f$e$a(android.webkit.JsPromptResult jsPromptResult, kotlin.jvm.internal.G item, kotlin.jvm.internal.D item2) {
        super(1);
        this.e = jsPromptResult;
        this.i = item;
        this.j = item2;
    }

    public static void a(android.webkit.JsPromptResult jsPromptResult, kotlin.jvm.internal.G item, kotlin.jvm.internal.D item2, b item3, j item4) {
        g2.b$f$e$a.c(jsPromptResult, item, item2, item3, item4);
    }

    public static final void c(android.webkit.JsPromptResult jsPromptResult, kotlin.jvm.internal.G item, kotlin.jvm.internal.D item2, b dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$field");
        kotlin.jvm.internal.p.g((Object) item2, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        if (jsPromptResult == null) {
            item2.e = true;
            ((y4.d) dialog).dismiss();
            return;
        }
        Object object = item.e;
        String text = (String) object;
        jsPromptResult.confirm(text);
        item2.e = true;
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Qs;
        item2.h(value);
        android.webkit.JsPromptResult jsPromptResult = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        kotlin.jvm.internal.D item4 = this.j;
        r item5 = new r(jsPromptResult, item3, item4);
        item.e((d$b) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
