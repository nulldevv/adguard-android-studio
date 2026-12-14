package e7;

/** UShort.kt */
public final class B implements Comparable {
    public static final e7.B$a i;
    public final short e;

    static {
        e7.B$a item = new e7.B$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public B(short value) {
        this.e = value;
    }

    public static final e7.B c(short value) {
        return new e7.B(value);
    }

    public static short d(short value) {
        return value;
    }

    public static boolean e(short value, Object object) {
        boolean flag = object instanceof e7.B;
        if (flag) {
            e7.B item = (e7.B) object;
            short value2 = item.j();
            if ((int) value == (int) value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int f(short value) {
        return Short.hashCode(value);
    }

    public static String i(short value) {
        int value2 = ((int) value & 65535);
        return String.valueOf(value2);
    }

    public int compareTo(Object object) {
        e7.B item = (e7.B) object;
        short value = item.j();
        short value2 = this.j();
        int value3 = ((int) value2 & 65535);
        int value4 = ((int) value & 65535);
        return kotlin.jvm.internal.p.i(value3, value4);
    }

    public boolean equals(Object object) {
        short value = this.e;
        return e7.B.e(value, object);
    }

    public int hashCode() {
        short value = this.e;
        return e7.B.f(value);
    }

    public final short j() {
        return this.e;
    }

    public String toString() {
        short value = this.e;
        return e7.B.i(value);
    }
}
