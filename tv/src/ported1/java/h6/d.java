package h6;

/** Pow2.java */
public final class d {
    private d() {}

    public static int a(int value) {
        int value2 = (value - 1);
        int value3 = Integer.numberOfLeadingZeros(value2);
        int value4 = (32 - value3);
        return (1 << value4);
    }
}
