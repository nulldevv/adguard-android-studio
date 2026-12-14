package n4;

/** MigrationManagerImpl.kt */
public final class i$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final n4.i j;

    public i$d(String text, int value, n4.i item) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = item;
    }

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        String text = this.e;
        ((U3.d) item).h(text);
        int value = this.i;
        n4.i$d$a item2 = new n4.i$d$a(value);
        item.i((t7.a) item2);
        n4.i item3 = this.j;
        int value2 = this.i;
        n4.i$d$b item4 = new n4.i$d$b(item3, value2);
        item.i((t7.a) item4);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
