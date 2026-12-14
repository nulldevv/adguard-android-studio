package s7;

/** WireFormat.java */
public final class z {
    public static final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    private z() {}

    static {
        int value = s7.z.c(1, 3);
        a = value;
        int value2 = s7.z.c(1, 4);
        b = value2;
        int value3 = s7.z.c(2, 0);
        c = value3;
        int value4 = s7.z.c(3, 2);
        d = value4;
    }

    public static int a(int value) {
        return (value >>> 3);
    }

    public static int b(int value) {
        return (value & 7);
    }

    public static int c(int value, int value2) {
        int value3 = (value << 3);
        return (value3 | value2);
    }
}
