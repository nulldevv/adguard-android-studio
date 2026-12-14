package p2;

/** AtomicBoolean.android.kt */
public final class a {
    public final java.util.concurrent.atomic.AtomicBoolean a;

    public a(boolean flag) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(flag);
        this.a = atomicBoolean;
    }

    public final boolean a() {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.a;
        return atomicBoolean.get();
    }
}
