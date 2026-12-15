package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$dayOfYear$2 extends t {
    public DateTimeComponents$dayOfYear$2(Object value) {
        super(value, IncompleteLocalDate.class, "dayOfYear", "getDayOfYear()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteLocalDate)super.receiver).getDayOfYear();
    }

    public void set(Object value) {
        ((IncompleteLocalDate)super.receiver).setDayOfYear((Integer)value);
    }
}
