package kotlinx.datetime.internal.format.parser;

import kotlinx.datetime.internal.UtilKt;
import kotlinx.datetime.internal.format.parser.NumberConsumptionError$Conflicting;

/** NumberConsumer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u00a2\u0006\u0002\u0010\u0006\u001a;\u0010\u0007\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n*\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n0\u000b2\u0006\u0010\f\u001a\u0002H\t2\u0006\u0010\r\u001a\u0002H\nH\u0002\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"},
    d2 = {"parseAsciiInt", "", "", "start", "end", "parseAsciiIntOrNull", "(Ljava/lang/CharSequence;II)Ljava/lang/Integer;", "setWithoutReassigning", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "Object", "Type", "Lkotlinx/datetime/internal/format/parser/AssignableField;", "receiver", "value", "(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "kotlinx-datetime"},
    k = 2,
    mv = {1, 9, 0},
    xi = 48
)
public final class NumberConsumerKt {
    private NumberConsumerKt() {}

    public static final int access$parseAsciiInt(CharSequence charSequence, int number, int number2) {
        return parseAsciiInt(charSequence, number, number2);
    }

    public static final Integer access$parseAsciiIntOrNull(CharSequence charSequence, int number, int number2) {
        return parseAsciiIntOrNull(charSequence, number, number2);
    }

    public static final NumberConsumptionError access$setWithoutReassigning(AssignableField assignableField, Object value, Object value2) {
        return setWithoutReassigning(assignableField, value, value2);
    }

    private static final int parseAsciiInt(CharSequence charSequence, int number, int number2) {
        int number3 = 0;

        while (number < number2) {
            number3 = number3 * 10 + UtilKt.asciiDigitToInt(charSequence.charAt(number));
            number++;
        }

        return number3;
    }

    private static final Integer parseAsciiIntOrNull(CharSequence charSequence, int number, int number2) {
        int number3 = 0;

        while (number < number2) {
            number3 = number3 * 10 + UtilKt.asciiDigitToInt(charSequence.charAt(number));
            if (number3 < 0) {
                return null;
            }

            number++;
        }

        return number3;
    }

    private static final NumberConsumptionError setWithoutReassigning(AssignableField assignableField, Object value, Object value2) {
        Object value3 = assignableField.trySetWithoutReassigning(value, value2);
        return value3 == null ? null : new NumberConsumptionError$Conflicting(value3);
    }
}
