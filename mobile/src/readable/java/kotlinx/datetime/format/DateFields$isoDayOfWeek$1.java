package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalDateFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateFields$isoDayOfWeek$1 extends v {
    public static final DateFields$isoDayOfWeek$1 INSTANCE = new DateFields$isoDayOfWeek$1();

    public DateFields$isoDayOfWeek$1() {
        super(DateFieldContainer.class, "isoDayOfWeek", "getIsoDayOfWeek()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((DateFieldContainer)value).getIsoDayOfWeek();
    }

    public void set(Object value, Object value2) {
        ((DateFieldContainer)value).setIsoDayOfWeek((Integer)value2);
    }
}
