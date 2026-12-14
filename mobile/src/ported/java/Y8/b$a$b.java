package Y8;

/** Mutex.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Y8.b e;
    public final Y8.b$a i;

    public b$a$b(Y8.b item, Y8.b$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y8.b.l();
        Y8.b item = this.e;
        Y8.b$a item2 = this.i;
        Object object = item2.i;
        atomicReferenceFieldUpdater.set((Object) item, object);
        Y8.b item3 = this.e;
        Y8.b$a item4 = this.i;
        Object object2 = item4.i;
        item3.b(object2);
    }
}
