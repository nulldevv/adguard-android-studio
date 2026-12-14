package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.internal.D k;

    public b$g$d(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.D item3) {
        super(1);
        this.e = function1;
        this.i = item;
        this.j = item2;
        this.k = item3;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.functions.Function1 function1 = this.e;
        kotlin.jvm.internal.G item2 = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        kotlin.jvm.internal.D item4 = this.k;
        g2.b$g$d$a item5 = new g2.b$g$d$a(function1, item2, item3, item4);
        item.q((kotlin.jvm.functions.Function1) item5);
        g2.b$g$d$b item6 = g2.b$g$d$b.e;
        item.o((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
