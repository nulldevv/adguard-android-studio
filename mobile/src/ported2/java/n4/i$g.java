package n4;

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

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("Adaptation results");
        String text = this.e;
        n4.i$g$a item2 = new n4.i$g$a(text);
        item.i((t7.a) item2);
        String text2 = this.i;
        n4.i$g$b item3 = new n4.i$g$b(text2);
        item.i((t7.a) item3);
        String text3 = this.j;
        n4.i$g$c item4 = new n4.i$g$c(text3);
        item.i((t7.a) item4);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
