package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/** R8$$SyntheticClass */
public final class e {
    private e() {}

    public static boolean a(AtomicReference atomicReference, Object value, Object value2) {
        while (!atomicReference.compareAndSet(value, value2)) {
            if (atomicReference.get() != value) {
                return false;
            }
        }

        return true;
    }
}
