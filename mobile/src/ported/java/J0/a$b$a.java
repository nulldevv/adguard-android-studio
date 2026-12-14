package J0;

/** PeriodicUpdateJobFactory.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k1.d e;
    public final J0.a$a i;

    public a$b$a(k1.d item, J0.a$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.g((Object) onComplete, "onComplete");
        k1.d item = this.e;
        J0.a$a item2 = this.i;
        J0.a$b$a$a item3 = new J0.a$b$a$a(onComplete, item2);
        ((M3.c) item).c("application", (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        e7.E item = e7.E.a;
        return item;
    }
}
