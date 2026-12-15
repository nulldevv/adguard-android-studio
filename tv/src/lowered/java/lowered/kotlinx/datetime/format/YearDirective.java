package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.YearDirective) */
public final class YearDirective {
    public boolean isYearOfEra;
    /** Lkotlinx/datetime/format/Padding; */
    public Object padding;

    /** <init>(Lkotlinx/datetime/format/Padding;Z)V */
    public static void initialize(Object self, Object padding, int isYearOfEra) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "padding";
                    api.kotlin.jvm.internal.Intrinsics.f(padding, o0);
                    o0 = api.kotlinx.datetime.format.DateFields.INSTANCE;
                    o2 = ((api.kotlinx.datetime.format.DateFields) o0).getYear();
                    o0 = api.kotlinx.datetime.format.Padding.ZERO;
                    i1 = 4;
                    o6 = api.java.lang.Integer.valueOf(i1);
                    if (padding != o0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                case 3:
                    o3 = api.java.lang.Integer.valueOf(i1);
                    o0 = api.kotlinx.datetime.format.Padding.SPACE;
                    if (padding != o0) { block = 5; continue; }
                case 4:
                    o5 = o6;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    o5 = o0;
                case 6:
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    ((api.kotlinx.datetime.internal.format.SignedIntFieldFormatDirective) o1).$init(o2, o3, o4, o5, o6);
                    ((api.kotlinx.datetime.format.YearDirective) self).padding = padding;
                    ((api.kotlinx.datetime.format.YearDirective) self).isYearOfEra = isYearOfEra;
                    return;
            }
        }
    }

    /** <init>(Lkotlinx/datetime/format/Padding;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                case 2:
                    ((api.kotlinx.datetime.format.YearDirective) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.YearDirective ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.YearDirective) self).padding;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.YearDirective.class);
                    o1 = ((api.kotlinx.datetime.format.YearDirective) other).padding;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    i0 = ((api.kotlinx.datetime.format.YearDirective) self).isYearOfEra;
                    iA1 = ((api.kotlinx.datetime.format.YearDirective) other).isYearOfEra;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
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
                    o0 = ((api.kotlinx.datetime.format.YearDirective) self).padding;
                    o1 = api.kotlinx.datetime.format.YearDirective$WhenMappings.$EnumSwitchMapping$0;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = "year()";
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "year(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlinx.datetime.format.YearDirective) self).padding;
                    o1 = api.kotlinx.datetime.format.DateTimeFormatKt.toKotlinCode(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    i1 = ((api.kotlinx.datetime.format.YearDirective) self).isYearOfEra;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " /** TODO: the original format had an `y` directive, so the behavior is different on years earlier than 1 AD. See the [kotlinx.datetime.format.byUnicodePattern] documentation for details. */";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 5:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlinx.datetime.format.YearDirective) self).padding;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.kotlinx.datetime.format.YearDirective) self).isYearOfEra;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }
}
