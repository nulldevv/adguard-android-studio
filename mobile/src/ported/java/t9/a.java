package t9;

/** ZoneRulesInitializer.java */
public abstract class a {
    public static final t9.a a;
    public static final java.util.concurrent.atomic.AtomicBoolean b;
    public static final java.util.concurrent.atomic.AtomicReference c;

    static {
        t9.a$a item = new t9.a$a();
        a = item;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        b = atomicBoolean;
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        c = atomicReference;
    }

    public a() {}

    public static void a(t9.a item) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = t9.a.b;
        boolean flag = atomicBoolean.get();
        if (flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Already initialized");
            throw illegalStateException;
        }
        java.util.concurrent.atomic.AtomicReference atomicReference = t9.a.c;
        boolean flag2 = androidx.lifecycle.e.a(atomicReference, (Object) null, (Object) item);
        if (!flag2) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Initializer was already set, possibly with a default during initialization");
            throw illegalStateException2;
        }
    }
}
