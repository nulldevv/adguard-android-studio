package q3;

/** MigrationManagerImpl.kt */
public final class i$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q3.n e;

    public i$i(q3.n item) {
        super(1);
        this.e = item;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        ((X2.d) item).h("A point to go through");
        q3.n item2 = this.e;
        q3.i$i$a item3 = new q3.i$i$a(item2);
        item.i((B6.a) item3);
        q3.n item4 = this.e;
        q3.i$i$b item5 = new q3.i$i$b(item4);
        item.i((B6.a) item5);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
