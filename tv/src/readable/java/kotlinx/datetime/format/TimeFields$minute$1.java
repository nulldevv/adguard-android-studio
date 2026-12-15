package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$minute$1 extends v {
    public static final TimeFields$minute$1 INSTANCE = new TimeFields$minute$1();

    public TimeFields$minute$1() {
        super(TimeFieldContainer.class, "minute", "getMinute()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getMinute();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setMinute((Integer)value2);
    }
}
