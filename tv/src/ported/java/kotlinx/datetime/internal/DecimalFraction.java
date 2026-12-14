package kotlinx.datetime.internal;

/** math.kt */
public final class DecimalFraction implements Comparable {
    private final int digits;
    private final int fractionalPart;

    public DecimalFraction(int value, int value2) {
        this.fractionalPart = value;
        this.digits = value2;
        if (value2 < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Digits must be non-negative, but was ");
            stringBuilder.append(value2);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public int compareTo(Object object) {
        kotlinx.datetime.internal.DecimalFraction decimalFraction = (kotlinx.datetime.internal.DecimalFraction) object;
        return this.compareTo(decimalFraction);
    }

    public int compareTo(kotlinx.datetime.internal.DecimalFraction other) {
        kotlin.jvm.internal.p.f((Object) other, "other");
        int value = this.digits;
        int value2 = other.digits;
        int value3 = Math.max(value, value2);
        int value4 = this.fractionalPartWithNDigits(value3);
        int value5 = other.fractionalPartWithNDigits(value3);
        return kotlin.jvm.internal.p.h(value4, value5);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof kotlinx.datetime.internal.DecimalFraction;
        if (!flag) {
            return false;
        }
        kotlinx.datetime.internal.DecimalFraction decimalFraction = (kotlinx.datetime.internal.DecimalFraction) object;
        int value = this.compareTo(decimalFraction);
        if (value != 0) {
            return false;
        }
        return true;
    }

    public final int fractionalPartWithNDigits(int value) {
        int value2 = this.digits;
        if (value != value2) {
            if (value <= value2) {
                int value3 = this.fractionalPart;
                int[] array = kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                int value4 = this.digits;
                int value5 = (value4 - value);
                int value6 = array[value5];
                return (value3 / value6);
            }
            int value7 = this.fractionalPart;
            int[] array2 = kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
            int value8 = this.digits;
            int value9 = (value - value8);
            int value10 = array2[value9];
            int value11 = (value10 * value7);
            return value11;
        }
        int value12 = this.fractionalPart;
        return value12;
    }

    public final int getDigits() {
        return this.digits;
    }

    public final int getFractionalPart() {
        return this.fractionalPart;
    }

    public int hashCode() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
        throw unsupportedOperationException;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        int[] array = kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
        int value = this.digits;
        int value2 = array[value];
        int value3 = this.fractionalPart;
        int value4 = (value3 / value2);
        stringBuilder.append(value4);
        stringBuilder.append((char) 46);
        int value5 = this.fractionalPart;
        int value6 = (value5 % value2);
        int value7 = (value2 + value6);
        String text = String.valueOf(value7);
        String text2 = V7.o.s0(text, (CharSequence) "1");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text3, "toString(...)");
        return text3;
    }
}
