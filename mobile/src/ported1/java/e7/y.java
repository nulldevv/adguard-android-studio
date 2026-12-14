package e7;

/** ULong.kt */
public final class y implements Comparable {
    public static final e7.y$a i;
    public final long e;

    static {
        e7.y$a item = new e7.y$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public y(long value) {
        this.e = value;
    }

    public static final e7.y c(long value) {
        return new e7.y(value);
    }

    public static long d(long value) {
        return value;
    }

    public static boolean e(long value, Object object) {
        boolean flag = object instanceof e7.y;
        if (flag) {
            e7.y item = (e7.y) object;
            long value2 = item.j();
            int value3 = Long.compare(value, value2);
            if (value3 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int f(long value) {
        return Long.hashCode(value);
    }

    public static String i(long value) {
        return e7.G.c(value);
    }

    public int compareTo(Object object) {
        e7.y item = (e7.y) object;
        long value = item.j();
        long value2 = this.j();
        return e7.G.b(value2, value);
    }

    public boolean equals(Object object) {
        long value = this.e;
        return e7.y.e(value, object);
    }

    public int hashCode() {
        long value = this.e;
        return e7.y.f(value);
    }

    public final long j() {
        return this.e;
    }

    public String toString() {
        long value = this.e;
        return e7.y.i(value);
    }
}
