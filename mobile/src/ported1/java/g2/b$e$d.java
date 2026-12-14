package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$e$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.webkit.JsResult e;
    public final kotlin.jvm.internal.D i;

    public b$e$d(android.webkit.JsResult jsResult, kotlin.jvm.internal.D item) {
        super(1);
        this.e = jsResult;
        this.i = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.webkit.JsResult jsResult = this.e;
        kotlin.jvm.internal.D item2 = this.i;
        g2.b$e$d$a item3 = new g2.b$e$d$a(jsResult, item2);
        item.q((kotlin.jvm.functions.Function1) item3);
        g2.b$e$d$b item4 = g2.b$e$d$b.e;
        item.o((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
