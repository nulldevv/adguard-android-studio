package y7;

/** PlatformThreadLocalRandom.kt */
public final class a extends x7.a {
    public a() {
        super();
    }

    public int e(int value, int value2) {
        java.util.concurrent.ThreadLocalRandom threadLocalRandom = java.util.concurrent.ThreadLocalRandom.current();
        return threadLocalRandom.nextInt(value, value2);
    }

    public long g(long value, long value2) {
        java.util.concurrent.ThreadLocalRandom threadLocalRandom = java.util.concurrent.ThreadLocalRandom.current();
        return threadLocalRandom.nextLong(value, value2);
    }

    public java.util.Random h() {
        java.util.concurrent.ThreadLocalRandom threadLocalRandom = java.util.concurrent.ThreadLocalRandom.current();
        kotlin.jvm.internal.p.f((Object) threadLocalRandom, "current(...)");
        return threadLocalRandom;
    }
}
