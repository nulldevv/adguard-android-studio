package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$hour$2 extends t {
    public DateTimeComponents$hour$2(Object value) {
        super(value, IncompleteLocalTime.class, "hour", "getHour()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteLocalTime)super.receiver).getHour();
    }

    public void set(Object value) {
        ((IncompleteLocalTime)super.receiver).setHour((Integer)value);
    }
}
