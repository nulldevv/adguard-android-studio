package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e1.d e;
    public final D0.a$a i;

    public a$b$a(e1.d item, D0.a$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.f((Object) onComplete, "onComplete");
        e1.d item = this.e;
        D0.a$a item2 = this.i;
        D0.a$b$a$a item3 = new D0.a$b$a$a(onComplete, item2);
        ((P2.c) item).c("application", (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        m6.E item = m6.E.a;
        return item;
    }
}
