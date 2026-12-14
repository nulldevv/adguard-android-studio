package n4;

/** MigrationManagerImpl.kt */
public final class i$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final n4.n e;

    public i$i(n4.n item) {
        super(1);
        this.e = item;
    }

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("A point to go through");
        n4.n item2 = this.e;
        n4.i$i$a item3 = new n4.i$i$a(item2);
        item.i((t7.a) item3);
        n4.n item4 = this.e;
        n4.i$i$b item5 = new n4.i$i$b(item4);
        item.i((t7.a) item5);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
