package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.ReducedYearDirective) */
public final class ReducedYearDirective {
    public int base;
    public boolean isYearOfEra;

    /** <init>(IZ)V */
    public static void initialize(Object self, int base, int isYearOfEra) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.format.DateFields.INSTANCE;
        o0 = ((api.kotlinx.datetime.format.DateFields) o0).getYear();
        i1 = 2;
        ((api.kotlinx.datetime.internal.format.ReducedIntFieldDirective) self).$init(o0, i1, base);
        ((api.kotlinx.datetime.format.ReducedYearDirective) self).base = base;
        ((api.kotlinx.datetime.format.ReducedYearDirective) self).isYearOfEra = isYearOfEra;
        return;
    }

    /** <init>(IZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.kotlinx.datetime.format.ReducedYearDirective) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.ReducedYearDirective ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).base;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.ReducedYearDirective.class);
                    i1 = ((api.kotlinx.datetime.format.ReducedYearDirective) other).base;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).isYearOfEra;
                    iA1 = ((api.kotlinx.datetime.format.ReducedYearDirective) other).isYearOfEra;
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

    /** getBase()I */
    public static int getBase(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).base;
        return i0;
    }

    /** getBuilderRepresentation()Ljava/lang/String; */
    public static Object getBuilderRepresentation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "yearTwoDigits(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).base;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).isYearOfEra;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " /** TODO: the original format had an `y` directive, so the behavior is different on years earlier than 1 AD. See the [kotlinx.datetime.format.byUnicodePattern] documentation for details. */";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).base;
        i0 = api.java.lang.Integer.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.kotlinx.datetime.format.ReducedYearDirective) self).isYearOfEra;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }
}
