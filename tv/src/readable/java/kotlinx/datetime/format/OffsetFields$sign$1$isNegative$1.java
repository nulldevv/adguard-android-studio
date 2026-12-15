package kotlinx.datetime.format;

import kotlin.jvm.internal.v;

/** UtcOffsetFormat.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
final class OffsetFields$sign$1$isNegative$1 extends v {
    public static final OffsetFields$sign$1$isNegative$1 INSTANCE = new OffsetFields$sign$1$isNegative$1();

    public OffsetFields$sign$1$isNegative$1() {
        super(UtcOffsetFieldContainer.class, "isNegative", "isNegative()Ljava/lang/Boolean;", 0);
    }

    public Object get(Object value) {
        return ((UtcOffsetFieldContainer)value).isNegative();
    }

    public void set(Object value, Object value2) {
        ((UtcOffsetFieldContainer)value).setNegative((Boolean)value2);
    }
}
