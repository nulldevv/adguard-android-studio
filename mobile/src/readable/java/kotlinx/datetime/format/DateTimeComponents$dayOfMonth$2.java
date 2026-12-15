package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$dayOfMonth$2 extends t {
    public DateTimeComponents$dayOfMonth$2(Object value) {
        super(value, IncompleteLocalDate.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteLocalDate)super.receiver).getDayOfMonth();
    }

    public void set(Object value) {
        ((IncompleteLocalDate)super.receiver).setDayOfMonth((Integer)value);
    }
}
