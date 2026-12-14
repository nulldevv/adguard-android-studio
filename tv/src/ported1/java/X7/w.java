package X7;

/** CompletionState.kt */
public class w {
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater b;
    private volatile int _handled;
    public final Throwable a;

    static {
        Class type = X7.w.class;
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(type, "_handled");
        b = atomicIntegerFieldUpdater;
    }

    public w(Throwable throwable, boolean flag) {
        this.a = throwable;
        this._handled = (flag ? 1 : 0);
    }

    public w(Throwable throwable, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(throwable, ((value & 2) != 0 ? false : flag));
    }

    public final boolean a() {
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = X7.w.b;
        int value = atomicIntegerFieldUpdater.get((Object) this);
        if (value == 0) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = X7.w.b;
        return atomicIntegerFieldUpdater.compareAndSet((Object) this, 0, 1);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = X7.K.a((Object) this);
        stringBuilder.append(text);
        stringBuilder.append((char) 91);
        Throwable throwable = this.a;
        stringBuilder.append((Object) throwable);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
