package androidx.core.math;

public class MathUtils {
    private MathUtils() {}

    public static int clamp(int value, int minimum, int maximum) {
        if (value < minimum) return minimum;
        return value > maximum ? maximum : value;
    }

    public static long clamp(long value, long minimum, long maximum) {
        if (value < minimum) return minimum;
        return value > maximum ? maximum : value;
    }

    public static float clamp(float value, float minimum, float maximum) {
        if (value < minimum) return minimum;
        return value > maximum ? maximum : value;
    }

    public static double clamp(double value, double minimum, double maximum) {
        if (value < minimum) return minimum;
        return value > maximum ? maximum : value;
    }

    public static int addExact(int left, int right) {
        return Math.addExact(left, right);
    }

    public static long addExact(long left, long right) {
        try {
            return Math.addExact(left, right);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int subtractExact(int left, int right) {
        return Math.subtractExact(left, right);
    }

    public static long subtractExact(long left, long right) {
        try {
            return Math.subtractExact(left, right);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int multiplyExact(int left, int right) {
        return Math.multiplyExact(left, right);
    }

    public static long multiplyExact(long left, long right) {
        try {
            return Math.multiplyExact(left, right);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int decrementExact(int value) {
        return Math.decrementExact(value);
    }

    public static long decrementExact(long value) {
        try {
            return Math.decrementExact(value);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int incrementExact(int value) {
        return Math.incrementExact(value);
    }

    public static long incrementExact(long value) {
        try {
            return Math.incrementExact(value);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int negateExact(int value) {
        return Math.negateExact(value);
    }

    public static long negateExact(long value) {
        try {
            return Math.negateExact(value);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }

    public static int toIntExact(long value) {
        try {
            return Math.toIntExact(value);
        } catch (ArithmeticException overflow) {
            throw new ArithmeticException("integer overflow");
        }
    }
}
