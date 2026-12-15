package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$amPm$1 extends v {
    public static final TimeFields$amPm$1 INSTANCE = new TimeFields$amPm$1();

    public TimeFields$amPm$1() {
        super(TimeFieldContainer.class, "amPm", "getAmPm()Lkotlinx/datetime/format/AmPmMarker;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getAmPm();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setAmPm((AmPmMarker)value2);
    }
}
