package lowered.kotlinx.datetime.format;

/** UtcOffsetFormat.kt (kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) */
public final class UtcOffsetSecondOfMinuteDirective {
    /** Lkotlinx/datetime/format/Padding; */
    public Object padding;

    /** <init>(Lkotlinx/datetime/format/Padding;)V */
    public static void initialize(Object self, Object padding) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "padding";
                    api.kotlin.jvm.internal.Intrinsics.g(padding, o0);
                    o0 = api.kotlinx.datetime.format.OffsetFields.INSTANCE;
                    o0 = ((api.kotlinx.datetime.format.OffsetFields) o0).getSecondsOfMinute();
                    o1 = api.kotlinx.datetime.format.Padding.ZERO;
                    i2 = 2;
                    if (padding != o1) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = 1;
                case 3:
                    o3 = api.kotlinx.datetime.format.Padding.SPACE;
                    if (padding != o3) { block = 5; continue; }
                case 4:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    ((api.kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective) self).$init(o0, i1, o2);
                    ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) self).padding = padding;
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) self).padding;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective.class);
                    other = ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) other).padding;
                    if (o0 != other) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getBuilderRepresentation()Ljava/lang/String; */
    public static Object getBuilderRepresentation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) self).padding;
                    o1 = api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective$WhenMappings.$EnumSwitchMapping$0;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = "offsetSecondsOfMinute()";
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "offsetSecondsOfMinute(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) self).padding;
                    o1 = api.kotlinx.datetime.format.DateTimeFormatKt.toKotlinCode(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.UtcOffsetSecondOfMinuteDirective) self).padding;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }
}
