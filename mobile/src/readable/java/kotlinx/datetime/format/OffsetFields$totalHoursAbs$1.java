package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** UtcOffsetFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class OffsetFields$totalHoursAbs$1 extends v {
    public static final OffsetFields$totalHoursAbs$1 INSTANCE = new OffsetFields$totalHoursAbs$1();

    public OffsetFields$totalHoursAbs$1() {
        super(UtcOffsetFieldContainer.class, "totalHoursAbs", "getTotalHoursAbs()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((UtcOffsetFieldContainer)value).getTotalHoursAbs();
    }

    public void set(Object value, Object value2) {
        ((UtcOffsetFieldContainer)value).setTotalHoursAbs((Integer)value2);
    }
}
