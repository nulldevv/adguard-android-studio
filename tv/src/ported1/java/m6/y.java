package m6;

/** ULong.kt */
public final class y implements Comparable {
    public static final m6.y$a i;
    public final long e;

    static {
        m6.y$a item = new m6.y$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public y(long value) {
        this.e = value;
    }

    public static final m6.y d(long value) {
        return new m6.y(value);
    }

    public static long e(long value) {
        return value;
    }

    public static boolean f(long value, Object object) {
        boolean flag = object instanceof m6.y;
        if (flag) {
            m6.y item = (m6.y) object;
            long value2 = item.j();
            int value3 = Long.compare(value, value2);
            if (value3 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int g(long value) {
        return Long.hashCode(value);
    }

    public static String i(long value) {
        return m6.G.c(value);
    }

    public int compareTo(Object object) {
        m6.y item = (m6.y) object;
        long value = item.j();
        long value2 = this.j();
        return m6.G.b(value2, value);
    }

    public boolean equals(Object object) {
        long value = this.e;
        return m6.y.f(value, object);
    }

    public int hashCode() {
        long value = this.e;
        return m6.y.g(value);
    }

    public final long j() {
        return this.e;
    }

    public String toString() {
        long value = this.e;
        return m6.y.i(value);
    }
}
