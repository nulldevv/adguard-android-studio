package androidx.core.os;

/** ProcessCompat.java */
class ProcessCompat$Api24Impl {
    private ProcessCompat$Api24Impl() {}

    public static boolean isApplicationUid(int value) {
        return android.os.Process.isApplicationUid(value);
    }
}
