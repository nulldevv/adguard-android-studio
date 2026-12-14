package androidx.core.os;

/** ProcessCompat.java */
public final class ProcessCompat {
    private ProcessCompat() {}

    public static boolean isApplicationUid(int value) {
        return androidx.core.os.ProcessCompat$Api24Impl.isApplicationUid(value);
    }
}
