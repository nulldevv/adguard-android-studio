package f5;

/** MutableMonitoringRegistry.java */
public final class g {
    public static final f5.g b;
    public static final f5.g$b c;
    public final java.util.concurrent.atomic.AtomicReference a;

    static {
        f5.g item = new f5.g();
        b = item;
        f5.g$b item2 = new f5.g$b((f5.g$a) null);
        c = item2;
    }

    public g() {
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        this.a = atomicReference;
    }

    public static f5.g b() {
        return f5.g.b;
    }

    public i5.b a() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.a;
        Object object = atomicReference.get();
        i5.b item = (i5.b) object;
        if (item != null) {
            return item;
        }
        f5.g$b item2 = f5.g.c;
        return item2;
    }
}
