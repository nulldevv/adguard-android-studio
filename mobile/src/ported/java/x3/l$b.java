package x3;

/** HttpResponseExtensions.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Q3.l e;

    public l$b(Q3.l item) {
        super(1);
        this.e = item;
    }

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("Request execution status");
        Q3.l item2 = this.e;
        x3.l$b$a item3 = new x3.l$b$a(item2);
        item.i((t7.a) item3);
        Q3.l item4 = this.e;
        x3.l$b$b item5 = new x3.l$b$b(item4);
        item.i((t7.a) item5);
        Q3.l item6 = this.e;
        x3.l$b$c item7 = new x3.l$b$c(item6);
        item.i((t7.a) item7);
        Q3.l item8 = this.e;
        x3.l$b$d item9 = new x3.l$b$d(item8);
        item.i((t7.a) item9);
        Q3.l item10 = this.e;
        Exception exception = item10.b();
        if (exception == null) {
            return;
        }
        x3.l$b$e item11 = new x3.l$b$e(exception);
        item.i((t7.a) item11);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
