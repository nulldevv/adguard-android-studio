package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$monthNumber$2 extends t {
    public DateTimeComponents$monthNumber$2(Object value) {
        super(value, IncompleteLocalDate.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteLocalDate)super.receiver).getMonthNumber();
    }

    public void set(Object value) {
        ((IncompleteLocalDate)super.receiver).setMonthNumber((Integer)value);
    }
}
