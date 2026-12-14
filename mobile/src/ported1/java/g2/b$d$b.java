package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final android.webkit.JsResult i;
    public final kotlin.jvm.internal.D j;
    public final t7.a k;

    public b$d$b(boolean flag, android.webkit.JsResult jsResult, kotlin.jvm.internal.D item, t7.a item2) {
        super(1);
        this.e = flag;
        this.i = jsResult;
        this.j = item;
        this.k = item2;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.w(true);
        boolean flag = this.e;
        android.webkit.JsResult jsResult = this.i;
        kotlin.jvm.internal.D item2 = this.j;
        t7.a item3 = this.k;
        g2.b$d$b$a item4 = new g2.b$d$b$a(flag, jsResult, item2, item3);
        item.m((kotlin.jvm.functions.Function1) item4);
        boolean flag2 = this.e;
        g2.b$d$b$b item5 = new g2.b$d$b$b(flag2);
        item.o((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
