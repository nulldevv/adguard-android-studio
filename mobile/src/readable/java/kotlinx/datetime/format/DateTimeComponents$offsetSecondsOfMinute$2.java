package kotlinx.datetime.format;

import kotlin.jvm.internal.t;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponents$offsetSecondsOfMinute$2 extends t {
    public DateTimeComponents$offsetSecondsOfMinute$2(Object value) {
        super(value, IncompleteUtcOffset.class, "secondsOfMinute", "getSecondsOfMinute()Ljava/lang/Integer;", 0);
    }

    public Object get() {
        return ((IncompleteUtcOffset)super.receiver).getSecondsOfMinute();
    }

    public void set(Object value) {
        ((IncompleteUtcOffset)super.receiver).setSecondsOfMinute((Integer)value);
    }
}
