package J0;

/** PeriodicUpdateJobFactory.kt */
public final class a$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k1.d e;

    public a$h$a(k1.d item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.g((Object) onComplete, "onComplete");
        k1.d item = this.e;
        J0.a$h$a$a item2 = new J0.a$h$a$a(onComplete);
        ((M3.c) item).c("safebrowsing", (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        e7.E item = e7.E.a;
        return item;
    }
}
