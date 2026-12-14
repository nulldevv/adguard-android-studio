package g2;
import y4.d$b;
import y4.b;
import t7.a;
import i5.d;
import g2.i;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final android.webkit.JsResult i;
    public final kotlin.jvm.internal.D j;
    public final a k;

    public b$d$b$a(boolean flag, android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, a item2) {
        super(1);
        this.e = flag;
        this.i = jsResult;
        this.j = item;
        this.k = item2;
    }

    public static void a(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, a item2, b item3, j item4) {
        g2.b$d$b$a.c(jsResult, item, item2, item3, item4);
    }

    public static final void c(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, a item2, b dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) item2, "$customAction");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        if (jsResult == null) {
            item.e = true;
            item2.invoke();
            ((y4.d) dialog).dismiss();
            return;
        }
        jsResult.confirm();
        item.e = true;
        item2.invoke();
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        boolean flag = this.e;
        if (!flag) {
            int value = l.Os;
            item2.h(value);
            android.webkit.JsResult jsResult = this.i;
            kotlin.jvm.internal.D item3 = this.j;
            a item4 = this.k;
            i item5 = new i(jsResult, item3, item4);
            item.e((d$b) item5);
            return;
        }
        int value2 = l.Ps;
        item2.h(value2);
        android.webkit.JsResult jsResult2 = this.i;
        kotlin.jvm.internal.D item6 = this.j;
        a item7 = this.k;
        i item8 = new i(jsResult2, item6, item7);
        item.e((d$b) item8);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
