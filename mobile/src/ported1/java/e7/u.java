package e7;

/** UByte.kt */
public final class u implements Comparable {
    public static final e7.u$a i;
    public final byte e;

    static {
        e7.u$a item = new e7.u$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public u(byte value) {
        this.e = value;
    }

    public static final e7.u c(byte value) {
        return new e7.u(value);
    }

    public static byte d(byte value) {
        return value;
    }

    public static boolean e(byte value, Object object) {
        boolean flag = object instanceof e7.u;
        if (flag) {
            e7.u item = (e7.u) object;
            byte value2 = item.j();
            if ((int) value == (int) value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int f(byte value) {
        return Byte.hashCode(value);
    }

    public static String i(byte value) {
        int value2 = ((int) value & 255);
        return String.valueOf(value2);
    }

    public int compareTo(Object object) {
        e7.u item = (e7.u) object;
        byte value = item.j();
        byte value2 = this.j();
        int value3 = ((int) value2 & 255);
        int value4 = ((int) value & 255);
        return kotlin.jvm.internal.p.i(value3, value4);
    }

    public boolean equals(Object object) {
        byte value = this.e;
        return e7.u.e(value, object);
    }

    public int hashCode() {
        byte value = this.e;
        return e7.u.f(value);
    }

    public final byte j() {
        return this.e;
    }

    public String toString() {
        byte value = this.e;
        return e7.u.i(value);
    }
}
