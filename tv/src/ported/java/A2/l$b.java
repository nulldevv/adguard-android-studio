package A2;

/** HttpResponseExtensions.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T2.l e;

    public l$b(T2.l item) {
        super(1);
        this.e = item;
    }

    public final void a(X2.e item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$tablePrinter");
        ((X2.d) item).h("Request execution status");
        T2.l item2 = this.e;
        A2.l$b$a item3 = new A2.l$b$a(item2);
        item.i((B6.a) item3);
        T2.l item4 = this.e;
        A2.l$b$b item5 = new A2.l$b$b(item4);
        item.i((B6.a) item5);
        T2.l item6 = this.e;
        A2.l$b$c item7 = new A2.l$b$c(item6);
        item.i((B6.a) item7);
        T2.l item8 = this.e;
        A2.l$b$d item9 = new A2.l$b$d(item8);
        item.i((B6.a) item9);
        T2.l item10 = this.e;
        Exception exception = item10.b();
        if (exception == null) {
            return;
        }
        A2.l$b$e item11 = new A2.l$b$e(exception);
        item.i((B6.a) item11);
    }

    public Object invoke(Object object) {
        X2.e item = (X2.e) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
