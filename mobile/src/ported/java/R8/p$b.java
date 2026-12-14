package R8;

/** Produce.kt */
public final class p$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final P8.l e;

    public p$b(P8.l item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        P8.l item = this.e;
        e7.o$a item2 = e7.o.e;
        e7.E item3 = e7.E.a;
        Object object = e7.o.a((Object) item3);
        ((j7.d) item).resumeWith(object);
    }
}
