package m6;

/** UInt.kt */
public final class w implements Comparable {
    public static final m6.w$a i;
    public final int e;

    static {
        m6.w$a item = new m6.w$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public w(int value) {
        this.e = value;
    }

    public static final m6.w d(int value) {
        return new m6.w(value);
    }

    public static int e(int value) {
        return value;
    }

    public static boolean f(int value, Object object) {
        boolean flag = object instanceof m6.w;
        if (flag) {
            m6.w item = (m6.w) object;
            int value2 = item.j();
            if (value == value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int g(int value) {
        return Integer.hashCode(value);
    }

    public static String i(int value) {
        long value2 = (long) value;
        long value3 = (value2 & 4294967295L);
        return String.valueOf(value3);
    }

    public int compareTo(Object object) {
        m6.w item = (m6.w) object;
        int value = item.j();
        int value2 = this.j();
        return m6.G.a(value2, value);
    }

    public boolean equals(Object object) {
        int value = this.e;
        return m6.w.f(value, object);
    }

    public int hashCode() {
        int value = this.e;
        return m6.w.g(value);
    }

    public final int j() {
        return this.e;
    }

    public String toString() {
        int value = this.e;
        return m6.w.i(value);
    }
}
