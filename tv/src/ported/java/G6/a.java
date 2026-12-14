package G6;

/** PlatformThreadLocalRandom.kt */
public final class a extends F6.a {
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
        kotlin.jvm.internal.p.e((Object) threadLocalRandom, "current(...)");
        return threadLocalRandom;
    }
}
