package kotlinx.datetime.internal;

/** mathJvm.kt */
public final class MathJvmKt {
    private MathJvmKt() {}

    public static final int safeAdd(int value, int value2) {
        return Math.addExact(value, value2);
    }

    public static final long safeAdd(long value, long value2) {
        return Math.addExact(value, value2);
    }

    public static final int safeMultiply(int value, int value2) {
        return Math.multiplyExact(value, value2);
    }

    public static final long safeMultiply(long value, long value2) {
        return Math.multiplyExact(value, value2);
    }
}
