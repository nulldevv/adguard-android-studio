package m6;

/** LazyJVM.kt */
public final class q implements m6.g, java.io.Serializable {
    public static final m6.q$a k;
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater l;
    public volatile B6.a e;
    public volatile Object i;
    public final Object j;

    static {
        m6.q$a item = new m6.q$a((kotlin.jvm.internal.h) null);
        k = item;
        Class type = Object.class;
        Class type2 = m6.q.class;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(type2, type, "i");
        l = atomicReferenceFieldUpdater;
    }

    public q(B6.a initializer) {
        kotlin.jvm.internal.p.f((Object) initializer, "initializer");
        this.e = initializer;
        m6.A item = m6.A.a;
        this.i = item;
        this.j = item;
    }

    public Object getValue() {
        Object object = this.i;
        m6.A item = m6.A.a;
        if (object == item) {
            B6.a item2 = this.e;
            if (item2 == null) {
                return this.i;
            }
            Object object2 = item2.invoke();
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m6.q.l;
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
        m6.A item = m6.A.a;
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
