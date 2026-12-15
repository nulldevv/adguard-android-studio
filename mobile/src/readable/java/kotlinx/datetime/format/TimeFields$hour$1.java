package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$hour$1 extends v {
    public static final TimeFields$hour$1 INSTANCE = new TimeFields$hour$1();

    public TimeFields$hour$1() {
        super(TimeFieldContainer.class, "hour", "getHour()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getHour();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setHour((Integer)value2);
    }
}
