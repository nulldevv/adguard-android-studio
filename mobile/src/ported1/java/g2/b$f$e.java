package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.webkit.JsPromptResult e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.D j;

    public b$f$e(android.webkit.JsPromptResult jsPromptResult, kotlin.jvm.internal.G item, kotlin.jvm.internal.D item2) {
        super(1);
        this.e = jsPromptResult;
        this.i = item;
        this.j = item2;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.webkit.JsPromptResult jsPromptResult = this.e;
        kotlin.jvm.internal.G item2 = this.i;
        kotlin.jvm.internal.D item3 = this.j;
        g2.b$f$e$a item4 = new g2.b$f$e$a(jsPromptResult, item2, item3);
        item.q((kotlin.jvm.functions.Function1) item4);
        g2.b$f$e$b item5 = g2.b$f$e$b.e;
        item.o((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
