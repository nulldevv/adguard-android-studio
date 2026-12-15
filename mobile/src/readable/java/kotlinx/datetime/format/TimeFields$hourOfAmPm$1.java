package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$hourOfAmPm$1 extends v {
    public static final TimeFields$hourOfAmPm$1 INSTANCE = new TimeFields$hourOfAmPm$1();

    public TimeFields$hourOfAmPm$1() {
        super(TimeFieldContainer.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getHourOfAmPm();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setHourOfAmPm((Integer)value2);
    }
}
