package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalDateFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateFields$dayOfMonth$1 extends v {
    public static final DateFields$dayOfMonth$1 INSTANCE = new DateFields$dayOfMonth$1();

    public DateFields$dayOfMonth$1() {
        super(DateFieldContainer.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((DateFieldContainer)value).getDayOfMonth();
    }

    public void set(Object value, Object value2) {
        ((DateFieldContainer)value).setDayOfMonth((Integer)value2);
    }
}
