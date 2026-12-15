package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalTimeFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class TimeFields$second$1 extends v {
    public static final TimeFields$second$1 INSTANCE = new TimeFields$second$1();

    public TimeFields$second$1() {
        super(TimeFieldContainer.class, "second", "getSecond()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((TimeFieldContainer)value).getSecond();
    }

    public void set(Object value, Object value2) {
        ((TimeFieldContainer)value).setSecond((Integer)value2);
    }
}
