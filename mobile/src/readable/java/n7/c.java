package n7;

/** progressionUtil.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\b\u0001\u0010\t\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b\u0002\u0010\n\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\b\u000e\u0010\n\u00a8\u0006\u000f"},
    d2 = {"", "a", "b", "e", "(II)I", "", "f", "(JJ)J", "c", "(III)I", "(JJJ)J", "start", "end", "step", "d", "kotlin-stdlib"},
    k = 2,
    mv = {1, 9, 0}
)
public final class c {
    private c() {}

    public static final int a(int number, int number2, int number3) {
        return e(e(number, number3) - e(number2, number3), number3);
    }

    public static final long b(long number, long number2, long number3) {
        return f(f(number, number3) - f(number2, number3), number3);
    }

    public static final int c(int number, int number2, int number3) {
        if (number3 > 0) {
            if (number < number2) {
                number2 -= a(number2, number, number3);
            }
        } else {
            if (number3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }

            if (number > number2) {
                number2 += a(number, number2, -number3);
            }
        }

        return number2;
    }

    public static final long d(long start, long end, long step) {
        long number;
        int number2 = (number = step - 0L) == 0L ? 0 : (number < 0L ? -1 : 1);
        if (number2 > 0) {
            if (start < end) {
                end -= b(end, start, step);
            }
        } else {
            if (number2 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }

            if (start > end) {
                end += b(start, end, -step);
            }
        }

        return end;
    }

    public static final int e(int number, int number2) {
        number %= number2;
        if (number < 0) {
            number += number2;
        }

        return number;
    }

    public static final long f(long number, long number2) {
        number %= number2;
        if (number < 0L) {
            number += number2;
        }

        return number;
    }
}
