package g8;

/** Semaphore.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final g8.d e;

    public d$b(g8.d item) {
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
        g8.d item = this.e;
        item.h();
    }
}
