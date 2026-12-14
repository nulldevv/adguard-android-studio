package kotlinx.datetime.format;

/** DateTimeFormat.kt */
public final class DateTimeFormatKt {
    private static final e7.g allFormatConstants$delegate;

    private DateTimeFormatKt() {}

    static {
        kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2 item = kotlinx.datetime.format.DateTimeFormatKt$allFormatConstants$2.INSTANCE;
        e7.g item2 = e7.h.b((t7.a) item);
        allFormatConstants$delegate = item2;
    }

    public static final java.util.List access$getAllFormatConstants() {
        return kotlinx.datetime.format.DateTimeFormatKt.getAllFormatConstants();
    }

    private static final java.util.List getAllFormatConstants() {
        e7.g item = kotlinx.datetime.format.DateTimeFormatKt.allFormatConstants$delegate;
        Object object = item.getValue();
        return (java.util.List) object;
    }

    public static final int minDigits(kotlinx.datetime.format.Padding padding, int value) {
        kotlin.jvm.internal.p.g((Object) padding, "<this>");
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        if (padding != padding2) {
            return 1;
        }
        return value;
    }

    public static final Integer spaces(kotlinx.datetime.format.Padding padding, int value) {
        kotlin.jvm.internal.p.g((Object) padding, "<this>");
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.SPACE;
        if (padding != padding2) {
            return null;
        }
        Integer integer = Integer.valueOf(value);
        return integer;
    }

    public static final String toKotlinCode(kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.g((Object) padding, "<this>");
        int[] array = kotlinx.datetime.format.DateTimeFormatKt$WhenMappings.$EnumSwitchMapping$0;
        int value = ((Enum) padding).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return "Padding.NONE";
        }
        if (value2 == 2) {
            return "Padding.ZERO";
        }
        if (value2 != 3) {
            e7.l item = new e7.l();
            throw item;
        }
        return "Padding.SPACE";
    }
}
