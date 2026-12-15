package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$offsetHours$2 extends t {
    public DateTimeComponents$offsetHours$2(Object value) {
        super(value, IncompleteUtcOffset.class, "totalHoursAbs", "getTotalHoursAbs()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteUtcOffset)super.receiver).getTotalHoursAbs();
    }

    public void set(Object value) {
        ((IncompleteUtcOffset)super.receiver).setTotalHoursAbs((Integer)value);
    }
}
