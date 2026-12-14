package m6;

/** UShort.kt */
public final class B implements Comparable {
    public static final m6.B$a i;
    public final short e;

    static {
        m6.B$a item = new m6.B$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public B(short value) {
        this.e = value;
    }

    public static final m6.B d(short value) {
        return new m6.B(value);
    }

    public static short e(short value) {
        return value;
    }

    public static boolean f(short value, Object object) {
        boolean flag = object instanceof m6.B;
        if (flag) {
            m6.B item = (m6.B) object;
            short value2 = item.j();
            if ((int) value == (int) value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int g(short value) {
        return Short.hashCode(value);
    }

    public static String i(short value) {
        int value2 = ((int) value & 65535);
        return String.valueOf(value2);
    }

    public int compareTo(Object object) {
        m6.B item = (m6.B) object;
        short value = item.j();
        short value2 = this.j();
        int value3 = ((int) value2 & 65535);
        int value4 = ((int) value & 65535);
        return kotlin.jvm.internal.p.h(value3, value4);
    }

    public boolean equals(Object object) {
        short value = this.e;
        return m6.B.f(value, object);
    }

    public int hashCode() {
        short value = this.e;
        return m6.B.g(value);
    }

    public final short j() {
        return this.e;
    }

    public String toString() {
        short value = this.e;
        return m6.B.i(value);
    }
}
