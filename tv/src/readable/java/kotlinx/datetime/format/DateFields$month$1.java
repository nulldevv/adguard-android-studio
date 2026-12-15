package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalDateFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateFields$month$1 extends v {
    public static final DateFields$month$1 INSTANCE = new DateFields$month$1();

    public DateFields$month$1() {
        super(DateFieldContainer.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((DateFieldContainer)value).getMonthNumber();
    }

    public void set(Object value, Object value2) {
        ((DateFieldContainer)value).setMonthNumber((Integer)value2);
    }
}
