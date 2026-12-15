package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalDateFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateFields$dayOfYear$1 extends v {
    public static final DateFields$dayOfYear$1 INSTANCE = new DateFields$dayOfYear$1();

    public DateFields$dayOfYear$1() {
        super(DateFieldContainer.class, "dayOfYear", "getDayOfYear()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((DateFieldContainer)value).getDayOfYear();
    }

    public void set(Object value, Object value2) {
        ((DateFieldContainer)value).setDayOfYear((Integer)value2);
    }
}
