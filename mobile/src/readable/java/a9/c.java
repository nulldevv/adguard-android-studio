package a9;

import Z8.q;
import kotlin.jvm.internal.p;

/** SegmentedByteString.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"", "", "value", "fromIndex", "toIndex", "a", "([IIII)I", "LZ8/q;", "pos", "b", "(LZ8/q;I)I", "okio"},
    k = 2,
    mv = {1, 9, 0}
)
public final class c {
    private c() {}

    public static final int a(int[] indices, int number, int number2, int number3) {
        p.g(indices, "<this>");
        number3--;

        while (number2 <= number3) {
            int number4 = number2 + number3 >>> 1;
            int number5 = indices[number4];
            if (number5 < number) {
                number2 = number4 + 1;
            } else {
                if (number5 <= number) {
                    return number4;
                }

                number3 = number4 - 1;
            }
        }

        return -number2 - 1;
    }

    public static final int b(q value, int number) {
        p.g(value, "<this>");
        number = a(value.y(), number + 1, 0, value.z().length);
        if (number < 0) {
            number = ~number;
        }

        return number;
    }
}
