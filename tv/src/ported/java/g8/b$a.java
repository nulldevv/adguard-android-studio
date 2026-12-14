package g8;

/** Mutex.kt */
public final class b$a implements X7.l, X7.M0 {
    public final X7.m e;
    public final Object i;
    public final g8.b j;

    public b$a(g8.b item, X7.m item2, Object object) {
        this.j = item;
        this.e = item2;
        this.i = object;
    }

    public void a(m6.E item, kotlin.jvm.functions.Function1 function1) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g8.b.l();
        g8.b item2 = this.j;
        Object object = this.i;
        atomicReferenceFieldUpdater.set((Object) item2, object);
        X7.m item3 = this.e;
        g8.b item4 = this.j;
        g8.b$a$a item5 = new g8.b$a$a(item4, this);
        item3.h((Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public void b(kotlin.jvm.functions.Function1 function1) {
        X7.m item = this.e;
        item.b(function1);
    }

    public Object c(Object object, Object object2, kotlin.jvm.functions.Function1 function1) {
        m6.E item = (m6.E) object;
        return this.e(item, object2, function1);
    }

    public void d(c8.C item, int value) {
        X7.m item2 = this.e;
        item2.d(item, value);
    }

    public Object e(m6.E item, Object object, kotlin.jvm.functions.Function1 function1) {
        g8.b item2 = this.j;
        X7.m item3 = this.e;
        g8.b$a$b item4 = new g8.b$a$b(item2, this);
        Object object2 = item3.c((Object) item, object, (kotlin.jvm.functions.Function1) item4);
        if (object2 == null) {
            return object2;
        }
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g8.b.l();
        g8.b item5 = this.j;
        Object object3 = this.i;
        atomicReferenceFieldUpdater.set((Object) item5, object3);
        return object2;
    }

    public r6.g getContext() {
        X7.m item = this.e;
        return item.getContext();
    }

    public void h(Object object, kotlin.jvm.functions.Function1 function1) {
        m6.E item = (m6.E) object;
        this.a(item, function1);
    }

    public boolean j(Throwable throwable) {
        X7.m item = this.e;
        return item.j(throwable);
    }

    public void p(Object object) {
        X7.m item = this.e;
        item.p(object);
    }

    public void resumeWith(Object object) {
        X7.m item = this.e;
        item.resumeWith(object);
    }
}
