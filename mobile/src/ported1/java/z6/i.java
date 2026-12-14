package z6;

/** Definition.kt */
public final class i {
    private i() {}

    public static final Integer a(int value) {
        Integer integer = Integer.valueOf(value);
        if (value == -2147483648) {
            return null;
        }
        return integer;
    }

    public static final int b(int value, boolean flag) {
        if (!flag) {
            return value;
        }
        return -value;
    }
}
