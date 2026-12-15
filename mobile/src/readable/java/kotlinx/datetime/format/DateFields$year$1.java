package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** LocalDateFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateFields$year$1 extends v {
    public static final DateFields$year$1 INSTANCE = new DateFields$year$1();

    public DateFields$year$1() {
        super(DateFieldContainer.class, "year", "getYear()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((DateFieldContainer)value).getYear();
    }

    public void set(Object value, Object value2) {
        ((DateFieldContainer)value).setYear((Integer)value2);
    }
}
