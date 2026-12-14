package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e1.d e;

    public a$h$a(e1.d item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function1 onComplete) {
        kotlin.jvm.internal.p.f((Object) onComplete, "onComplete");
        e1.d item = this.e;
        D0.a$h$a$a item2 = new D0.a$h$a$a(onComplete);
        ((P2.c) item).c("safebrowsing", (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        m6.E item = m6.E.a;
        return item;
    }
}
