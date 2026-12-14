package e7;

/** LazyJVM.kt */
public final class q implements e7.g, java.io.Serializable {
    public static final e7.q$a k;
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater l;
    public volatile t7.a e;
    public volatile Object i;
    public final Object j;

    static {
        e7.q$a item = new e7.q$a((kotlin.jvm.internal.h) null);
        k = item;
        Class type = Object.class;
        Class type2 = e7.q.class;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(type2, type, "i");
        l = atomicReferenceFieldUpdater;
    }

    public q(t7.a initializer) {
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        this.e = initializer;
        e7.A item = e7.A.a;
        this.i = item;
        this.j = item;
    }

    public Object getValue() {
        Object object = this.i;
        e7.A item = e7.A.a;
        if (object == item) {
            t7.a item2 = this.e;
            if (item2 == null) {
                return this.i;
            }
            Object object2 = item2.invoke();
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e7.q.l;
            boolean flag = androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) this, (Object) item, object2);
            if (!flag) {
                return this.i;
            }
            this.e = null;
            return object2;
        }
        return object;
    }

    public boolean isInitialized() {
        Object object = this.i;
        e7.A item = e7.A.a;
        if (object == item) {
            return false;
        }
        return true;
    }

    public String toString() {
        boolean flag = this.isInitialized();
        if (!flag) {
            return "Lazy value not initialized yet.";
        }
        Object object = this.getValue();
        String text = String.valueOf(object);
        return text;
    }
}
