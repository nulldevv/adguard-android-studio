package U8;

/** Atomic.kt */
public abstract class b extends U8.y {
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater a;
    private volatile Object _consensus;

    static {
        Class type = Object.class;
        Class type2 = U8.b.class;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(type2, type, "_consensus");
        a = atomicReferenceFieldUpdater;
    }

    public b() {
        super();
        Object object = U8.a.a;
        this._consensus = object;
    }

    public final Object a(Object object) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U8.b.a;
        Object object2 = atomicReferenceFieldUpdater.get((Object) this);
        Object object3 = U8.a.a;
        if (object2 != object3) {
            this.b(object, object2);
            return object2;
        }
        Object object4 = this.d(object);
        Object object5 = this.c(object4);
        this.b(object, object5);
        return object5;
    }

    public abstract void b(Object object, Object object2);

    public final Object c(Object object) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U8.b.a;
        Object object2 = atomicReferenceFieldUpdater.get((Object) this);
        Object object3 = U8.a.a;
        if (object2 == object3) {
            boolean flag = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) this, object3, object);
            if (!flag) {
                return atomicReferenceFieldUpdater.get((Object) this);
            }
            return object;
        }
        return object2;
    }

    public abstract Object d(Object object);
}
