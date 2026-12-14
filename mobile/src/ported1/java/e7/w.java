package e7;

/** UInt.kt */
public final class w implements Comparable {
    public static final e7.w$a i;
    public final int e;

    static {
        e7.w$a item = new e7.w$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public w(int value) {
        this.e = value;
    }

    public static final e7.w c(int value) {
        return new e7.w(value);
    }

    public static int d(int value) {
        return value;
    }

    public static boolean e(int value, Object object) {
        boolean flag = object instanceof e7.w;
        if (flag) {
            e7.w item = (e7.w) object;
            int value2 = item.j();
            if (value == value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int f(int value) {
        return Integer.hashCode(value);
    }

    public static String i(int value) {
        long value2 = (long) value;
        long value3 = (value2 & 4294967295L);
        return String.valueOf(value3);
    }

    public int compareTo(Object object) {
        e7.w item = (e7.w) object;
        int value = item.j();
        int value2 = this.j();
        return e7.G.a(value2, value);
    }

    public boolean equals(Object object) {
        int value = this.e;
        return e7.w.e(value, object);
    }

    public int hashCode() {
        int value = this.e;
        return e7.w.f(value);
    }

    public final int j() {
        return this.e;
    }

    public String toString() {
        int value = this.e;
        return e7.w.i(value);
    }
}
