package Z7;

/** Produce.kt */
public final class p$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X7.l e;

    public p$b(X7.l item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        X7.l item = this.e;
        m6.o$a item2 = m6.o.e;
        m6.E item3 = m6.E.a;
        Object object = m6.o.a((Object) item3);
        ((r6.d) item).resumeWith(object);
    }
}
