package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** UtcOffsetFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class OffsetFields$secondsOfMinute$1 extends v {
    public static final OffsetFields$secondsOfMinute$1 INSTANCE = new OffsetFields$secondsOfMinute$1();

    public OffsetFields$secondsOfMinute$1() {
        super(UtcOffsetFieldContainer.class, "secondsOfMinute", "getSecondsOfMinute()Ljava/lang/Integer;", 0);
    }

    public Object get(Object value) {
        return ((UtcOffsetFieldContainer)value).getSecondsOfMinute();
    }

    public void set(Object value, Object value2) {
        ((UtcOffsetFieldContainer)value).setSecondsOfMinute((Integer)value2);
    }
}
