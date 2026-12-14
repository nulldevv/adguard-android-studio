package j6;

/** MutableMonitoringRegistry.java */
public final class g {
    public static final j6.g b;
    public static final j6.g$b c;
    public final java.util.concurrent.atomic.AtomicReference a;

    static {
        j6.g item = new j6.g();
        b = item;
        j6.g$b item2 = new j6.g$b((j6.g$a) null);
        c = item2;
    }

    public g() {
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        this.a = atomicReference;
    }

    public static j6.g b() {
        return j6.g.b;
    }

    public m6.b a() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        Object object = atomicReference.get();
        m6.b item = (m6.b) object;
        if (item != null) {
            return item;
        }
        j6.g$b item2 = j6.g.c;
        return item2;
    }
}
