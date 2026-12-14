package D6;

/** MathJVM.kt */
public class c extends D6.b {
    public c() {
        super();
    }

    public static int a(int value) {
        if (value >= 0) {
            if (value <= 0) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public static int b(long value) {
        int value2 = Long.compare(value, 0L);
        if (value2 >= 0) {
            if (value2 <= 0) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public static int c(double value) {
        boolean flag = Double.isNaN(value);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot round NaN value.");
            throw illegalArgumentException;
        }
        int value2 = (value == 2147483647.0d ? 0 : value > 2147483647.0d ? 1 : -1);
        if (value2 <= 0) {
            int value3 = (value == -2147483648.0d ? 0 : value < -2147483648.0d ? -1 : 1);
            if (value3 >= 0) {
                long value4 = Math.round(value);
                return (int) value4;
            }
            return -2147483648;
        }
        return 0x7fffffff;
    }

    public static int d(float value) {
        boolean flag = Float.isNaN(value);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot round NaN value.");
            throw illegalArgumentException;
        }
        return Math.round(value);
    }

    public static long e(double value) {
        boolean flag = Double.isNaN(value);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot round NaN value.");
            throw illegalArgumentException;
        }
        return Math.round(value);
    }
}
