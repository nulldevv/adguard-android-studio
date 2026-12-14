package q3;

/** MigrationManagerImpl.kt */
public final class i$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final String j;

    public i$g(String text, String text2, String text3) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = text3;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        ((X2.d) item).h("Adaptation results");
        String text = this.e;
        q3.i$g$a item2 = new q3.i$g$a(text);
        item.i((B6.a) item2);
        String text2 = this.i;
        q3.i$g$b item3 = new q3.i$g$b(text2);
        item.i((B6.a) item3);
        String text3 = this.j;
        q3.i$g$c item4 = new q3.i$g$c(text3);
        item.i((B6.a) item4);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
