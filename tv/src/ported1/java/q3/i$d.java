package q3;

/** MigrationManagerImpl.kt */
public final class i$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final q3.i j;

    public i$d(String text, int value, q3.i item) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = item;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        String text = this.e;
        ((X2.d) item).h(text);
        int value = this.i;
        q3.i$d$a item2 = new q3.i$d$a(value);
        item.i((B6.a) item2);
        q3.i item3 = this.j;
        int value2 = this.i;
        q3.i$d$b item4 = new q3.i$d$b(item3, value2);
        item.i((B6.a) item4);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
