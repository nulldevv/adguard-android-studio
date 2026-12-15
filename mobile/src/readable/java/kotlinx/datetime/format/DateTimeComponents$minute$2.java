package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$minute$2 extends t {
    public DateTimeComponents$minute$2(Object value) {
        super(value, IncompleteLocalTime.class, "minute", "getMinute()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteLocalTime)super.receiver).getMinute();
    }

    public void set(Object value) {
        ((IncompleteLocalTime)super.receiver).setMinute((Integer)value);
    }
}
