package androidx.core.util;

/** Preconditions.java */
public final class Preconditions {
    private Preconditions() {}

    public static void checkArgument(boolean flag) {
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
    }

    public static void checkArgument(boolean flag, Object object) {
        if (!flag) {
            String text = String.valueOf(object);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }

    public static void checkArgument(boolean flag, String text, Object[] array) {
        if (!flag) {
            String text2 = String.format(text, array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static float checkArgumentFinite(float value, String text) {
        boolean flag = Float.isNaN(value);
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text);
            stringBuilder.append(" must not be NaN");
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        boolean flag2 = Float.isInfinite(value);
        if (flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text);
            stringBuilder2.append(" must not be infinite");
            String text3 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value;
    }

    public static double checkArgumentInRange(double value, double value2, double value3, String text) {
        int value4 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value4 < 0) {
            java.util.Locale locale = java.util.Locale.US;
            Double item = Double.valueOf(value2);
            Double item2 = Double.valueOf(value3);
            Object[] array = new Object[] {text, item, item2};
            String text2 = String.format(locale, "%s is out of range of [%f, %f] (too low)", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        int value5 = (value == value3 ? 0 : value > value3 ? 1 : -1);
        if (value5 > 0) {
            java.util.Locale locale2 = java.util.Locale.US;
            Double item3 = Double.valueOf(value2);
            Double item4 = Double.valueOf(value3);
            Object[] array2 = new Object[] {text, item3, item4};
            String text3 = String.format(locale2, "%s is out of range of [%f, %f] (too high)", array2);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value;
    }

    public static float checkArgumentInRange(float value, float value2, float value3, String text) {
        int value4 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value4 < 0) {
            java.util.Locale locale = java.util.Locale.US;
            Float item = Float.valueOf(value2);
            Float item2 = Float.valueOf(value3);
            Object[] array = new Object[] {text, item, item2};
            String text2 = String.format(locale, "%s is out of range of [%f, %f] (too low)", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        int value5 = (value == value3 ? 0 : value > value3 ? 1 : -1);
        if (value5 > 0) {
            java.util.Locale locale2 = java.util.Locale.US;
            Float item3 = Float.valueOf(value2);
            Float item4 = Float.valueOf(value3);
            Object[] array2 = new Object[] {text, item3, item4};
            String text3 = String.format(locale2, "%s is out of range of [%f, %f] (too high)", array2);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value;
    }

    public static int checkArgumentInRange(int value, int value2, int value3, String text) {
        if (value < value2) {
            java.util.Locale locale = java.util.Locale.US;
            Integer integer = Integer.valueOf(value2);
            Integer integer2 = Integer.valueOf(value3);
            Object[] array = new Object[] {text, integer, integer2};
            String text2 = String.format(locale, "%s is out of range of [%d, %d] (too low)", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value > value3) {
            java.util.Locale locale2 = java.util.Locale.US;
            Integer integer3 = Integer.valueOf(value2);
            Integer integer4 = Integer.valueOf(value3);
            Object[] array2 = new Object[] {text, integer3, integer4};
            String text3 = String.format(locale2, "%s is out of range of [%d, %d] (too high)", array2);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value;
    }

    public static long checkArgumentInRange(long value, long value2, long value3, String text) {
        int value4 = Long.compare(value, value2);
        if (value4 < 0) {
            java.util.Locale locale = java.util.Locale.US;
            Long item = Long.valueOf(value2);
            Long item2 = Long.valueOf(value3);
            Object[] array = new Object[] {text, item, item2};
            String text2 = String.format(locale, "%s is out of range of [%d, %d] (too low)", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        int value5 = Long.compare(value, value3);
        if (value5 > 0) {
            java.util.Locale locale2 = java.util.Locale.US;
            Long item3 = Long.valueOf(value2);
            Long item4 = Long.valueOf(value3);
            Object[] array2 = new Object[] {text, item3, item4};
            String text3 = String.format(locale2, "%s is out of range of [%d, %d] (too high)", array2);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
            throw illegalArgumentException2;
        }
        return value;
    }

    public static int checkArgumentNonnegative(int value) {
        if (value < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        return value;
    }

    public static int checkArgumentNonnegative(int value, String text) {
        if (value < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return value;
    }

    public static int checkFlagsArgument(int value, int value2) {
        int value3 = (value & value2);
        if (value3 != value) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested flags 0x");
            String text = Integer.toHexString(value);
            stringBuilder.append(text);
            stringBuilder.append(", but only 0x");
            String text2 = Integer.toHexString(value2);
            stringBuilder.append(text2);
            stringBuilder.append(" are allowed");
            String text3 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        return value;
    }

    public static Object checkNotNull(Object object) {
        object.getClass();
        return object;
    }

    public static Object checkNotNull(Object object, Object object2) {
        if (object == null) {
            String text = String.valueOf(object2);
            NullPointerException nullPointerException = new NullPointerException(text);
            throw nullPointerException;
        }
        return object;
    }

    public static void checkState(boolean flag) {
        androidx.core.util.Preconditions.checkState(flag, (String) null);
    }

    public static void checkState(boolean flag, String text) {
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
    }

    public static CharSequence checkStringNotEmpty(CharSequence charSequence) {
        boolean flag = android.text.TextUtils.isEmpty(charSequence);
        if (flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        return charSequence;
    }

    public static CharSequence checkStringNotEmpty(CharSequence charSequence, Object object) {
        boolean flag = android.text.TextUtils.isEmpty(charSequence);
        if (flag) {
            String text = String.valueOf(object);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return charSequence;
    }

    public static CharSequence checkStringNotEmpty(CharSequence charSequence, String text, Object[] array) {
        boolean flag = android.text.TextUtils.isEmpty(charSequence);
        if (flag) {
            String text2 = String.format(text, array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        return charSequence;
    }
}
