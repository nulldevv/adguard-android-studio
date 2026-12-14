package g8;

/** Mutex.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final g8.b e;
    public final g8.b$a i;

    public b$a$b(g8.b item, g8.b$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g8.b.l();
        g8.b item = this.e;
        g8.b$a item2 = this.i;
        Object object = item2.i;
        atomicReferenceFieldUpdater.set((Object) item, object);
        g8.b item3 = this.e;
        g8.b$a item4 = this.i;
        Object object2 = item4.i;
        item3.a(object2);
    }
}
