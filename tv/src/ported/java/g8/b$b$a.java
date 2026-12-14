package g8;

/** Mutex.kt */
public final class b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final g8.b e;
    public final Object i;

    public b$b$a(g8.b item, Object object) {
        super(1);
        this.e = item;
        this.i = object;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        g8.b item = this.e;
        Object object = this.i;
        item.a(object);
    }
}
