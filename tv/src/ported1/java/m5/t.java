package m5;

/** Random.java */
public final class t {
    public static final ThreadLocal a;

    private t() {}

    static {
        m5.t$a item = new m5.t$a();
        a = item;
    }

    public static java.security.SecureRandom a() {
        return m5.t.b();
    }

    public static java.security.SecureRandom b() {
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        ((java.util.Random) secureRandom).nextLong();
        return secureRandom;
    }

    public static byte[] c(int value) {
        byte[] array = new byte[value];
        ThreadLocal threadLocal = m5.t.a;
        Object object = threadLocal.get();
        java.security.SecureRandom secureRandom = (java.security.SecureRandom) object;
        secureRandom.nextBytes(array);
        return array;
    }
}
