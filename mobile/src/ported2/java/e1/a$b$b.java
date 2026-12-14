package e1;

/** PeriodicStatisticsMergeJobFactory.kt */
public final class a$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c1.n e;

    public a$b$b(c1.n item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.g((Object) onComplete, "onComplete");
        c1.n item = this.e;
        item.O();
        Boolean item2 = Boolean.TRUE;
        onComplete.invoke((Object) item2);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        e7.E item = e7.E.a;
        return item;
    }
}
