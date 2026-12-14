package P6;

/** Flowable.java */
public abstract class b {
    public static final int a;

    static {
        Integer integer = Integer.getInteger("rx3.buffer-size", 128);
        int value = integer.intValue();
        int value2 = Math.max(1, value);
        a = value2;
    }

    public b() {}

    public static int a() {
        return P6.b.a;
    }
}
