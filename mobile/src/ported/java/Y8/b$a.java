package Y8;

/** Mutex.kt */
public final class b$a implements P8.l, P8.M0 {
    public final P8.m e;
    public final Object i;
    public final Y8.b j;

    public b$a(Y8.b item, P8.m item2, Object object) {
        this.j = item;
        this.e = item2;
        this.i = object;
    }

    public void a(e7.E item, kotlin.jvm.functions.Function1 function1) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y8.b.l();
        Y8.b item2 = this.j;
        Object object = this.i;
        atomicReferenceFieldUpdater.set((Object) item2, object);
        P8.m item3 = this.e;
        Y8.b item4 = this.j;
        Y8.b$a$a item5 = new Y8.b$a$a(item4, this);
        item3.h((Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public void b(U8.C item, int value) {
        P8.m item2 = this.e;
        item2.b(item, value);
    }

    public Object c(e7.E item, Object object, kotlin.jvm.functions.Function1 function1) {
        Y8.b item2 = this.j;
        P8.m item3 = this.e;
        Y8.b$a$b item4 = new Y8.b$a$b(item2, this);
        Object object2 = item3.e((Object) item, object, (kotlin.jvm.functions.Function1) item4);
        if (object2 == null) {
            return object2;
        }
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y8.b.l();
        Y8.b item5 = this.j;
        Object object3 = this.i;
        atomicReferenceFieldUpdater.set((Object) item5, object3);
        return object2;
    }

    public void d(kotlin.jvm.functions.Function1 function1) {
        P8.m item = this.e;
        item.d(function1);
    }

    public Object e(Object object, Object object2, kotlin.jvm.functions.Function1 function1) {
        e7.E item = (e7.E) object;
        return this.c(item, object2, function1);
    }

    public j7.g getContext() {
        P8.m item = this.e;
        return item.getContext();
    }

    public void h(Object object, kotlin.jvm.functions.Function1 function1) {
        e7.E item = (e7.E) object;
        this.a(item, function1);
    }

    public boolean j(Throwable throwable) {
        P8.m item = this.e;
        return item.j(throwable);
    }

    public void o(Object object) {
        P8.m item = this.e;
        item.o(object);
    }

    public void resumeWith(Object object) {
        P8.m item = this.e;
        item.resumeWith(object);
    }
}
