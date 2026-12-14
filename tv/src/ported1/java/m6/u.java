package m6;

/** UByte.kt */
public final class u implements Comparable {
    public static final m6.u$a i;
    public final byte e;

    static {
        m6.u$a item = new m6.u$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public u(byte value) {
        this.e = value;
    }

    public static final m6.u d(byte value) {
        return new m6.u(value);
    }

    public static byte e(byte value) {
        return value;
    }

    public static boolean f(byte value, Object object) {
        boolean flag = object instanceof m6.u;
        if (flag) {
            m6.u item = (m6.u) object;
            byte value2 = item.j();
            if ((int) value == (int) value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int g(byte value) {
        return Byte.hashCode(value);
    }

    public static String i(byte value) {
        int value2 = ((int) value & 255);
        return String.valueOf(value2);
    }

    public int compareTo(Object object) {
        m6.u item = (m6.u) object;
        byte value = item.j();
        byte value2 = this.j();
        int value3 = ((int) value2 & 255);
        int value4 = ((int) value & 255);
        return kotlin.jvm.internal.p.h(value3, value4);
    }

    public boolean equals(Object object) {
        byte value = this.e;
        return m6.u.f(value, object);
    }

    public int hashCode() {
        byte value = this.e;
        return m6.u.g(value);
    }

    public final byte j() {
        return this.e;
    }

    public String toString() {
        byte value = this.e;
        return m6.u.i(value);
    }
}
