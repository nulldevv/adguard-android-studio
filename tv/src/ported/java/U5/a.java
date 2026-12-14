package U5;

/** ColorUtils.java */
public abstract class a {
    private a() {}

    public static int a(int value, int value2) {
        int value3 = (value & 0xffffff);
        int value4 = (value2 << 24);
        return (value3 | value4);
    }
}
