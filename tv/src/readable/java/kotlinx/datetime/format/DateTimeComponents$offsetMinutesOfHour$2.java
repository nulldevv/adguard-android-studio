package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$offsetMinutesOfHour$2 extends t {
    public DateTimeComponents$offsetMinutesOfHour$2(Object value) {
        super(value, IncompleteUtcOffset.class, "minutesOfHour", "getMinutesOfHour()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteUtcOffset)super.receiver).getMinutesOfHour();
    }

    public void set(Object value) {
        ((IncompleteUtcOffset)super.receiver).setMinutesOfHour((Integer)value);
    }
}
