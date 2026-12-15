package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** UtcOffsetFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class OffsetFields$minutesOfHour$1 extends v {
    public static final OffsetFields$minutesOfHour$1 INSTANCE = new OffsetFields$minutesOfHour$1();

    public OffsetFields$minutesOfHour$1() {
        super(UtcOffsetFieldContainer.class, "minutesOfHour", "getMinutesOfHour()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((UtcOffsetFieldContainer)value).getMinutesOfHour();
    }

    public void set(Object value, Object value2) {
        ((UtcOffsetFieldContainer)value).setMinutesOfHour((Integer)value2);
    }
}
