package Y0;

/** PeriodicStatisticsMergeJobFactory.kt */
public final class a$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W0.d e;

    public a$b$b(W0.d item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.f((Object) onComplete, "onComplete");
        W0.d item = this.e;
        item.D();
        Boolean item2 = Boolean.TRUE;
        onComplete.invoke((Object) item2);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        m6.E item = m6.E.a;
        return item;
    }
}
