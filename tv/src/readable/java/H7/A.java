package h7;

/** javaTypes.kt */
public final class A {
    private A() {}

    public static final boolean a(x value) {
        C value2;
        if (value instanceof C) {
            value2 = (C)value;
        } else {
            value2 = null;
        }

        boolean flag = false;
        boolean flag2 = flag;
        if (value2 != null) {
            flag2 = flag;
            if (value2.D() != null) {
                flag2 = flag;
                if (!value2.J()) {
                    flag2 = true;
                }
            }
        }

        return flag2;
    }
}
