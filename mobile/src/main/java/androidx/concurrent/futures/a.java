package androidx.concurrent.futures;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/** R8$$SyntheticClass */
public final class a {
    private a() {}

    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object value, Object value2, Object value3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(value, value2, value3)) {
            if (atomicReferenceFieldUpdater.get(value) != value2) {
                return false;
            }
        }

        return true;
    }
}
