package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** DateTimeComponents.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class DateTimeComponentsKt$timeZoneField$1 extends v {
    public static final DateTimeComponentsKt$timeZoneField$1 INSTANCE = new DateTimeComponentsKt$timeZoneField$1();

    public DateTimeComponentsKt$timeZoneField$1() {
        super(DateTimeComponentsContents.class, "timeZoneId", "getTimeZoneId()Ljava/lang/String;", 0);
    }

    public Object get(Object value) {
        return ((DateTimeComponentsContents)value).getTimeZoneId();
    }

    public void set(Object value, Object value2) {
        ((DateTimeComponentsContents)value).setTimeZoneId((String)value2);
    }
}
