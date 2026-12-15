package Z7;

import java.util.concurrent.atomic.AtomicReferenceArray;

/** R8$$SyntheticClass */
public final class i {
    private i() {}

    public static boolean a(AtomicReferenceArray atomicReferenceArray, int number, Object value, Object value2) {
        while (!atomicReferenceArray.compareAndSet(number, value, value2)) {
            if (atomicReferenceArray.get(number) != value) {
                return false;
            }
        }

        return true;
    }
}
