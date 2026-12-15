package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.MonthNameDirective) */
public final class MonthNameDirective {
    /** Lkotlinx/datetime/format/MonthNames; */
    public Object names;

    /** <init>(Lkotlinx/datetime/format/MonthNames;)V */
    public static void initialize(Object self, Object names) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "names";
        api.kotlin.jvm.internal.Intrinsics.g(names, o0);
        o0 = api.kotlinx.datetime.format.DateFields.INSTANCE;
        o0 = ((api.kotlinx.datetime.format.DateFields) o0).getMonth();
        o1 = ((api.kotlinx.datetime.format.MonthNames) names).getNames();
        o2 = "monthName";
        ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) self).$init(o0, o1, o2);
        ((api.kotlinx.datetime.format.MonthNameDirective) self).names = names;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.MonthNameDirective ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.MonthNameDirective) self).names;
                    o0 = ((api.kotlinx.datetime.format.MonthNames) o0).getNames();
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.MonthNameDirective.class);
                    other = ((api.kotlinx.datetime.format.MonthNameDirective) other).names;
                    other = ((api.kotlinx.datetime.format.MonthNames) other).getNames();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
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
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "monthName(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.format.MonthNameDirective) self).names;
        o1 = api.kotlinx.datetime.format.LocalDateFormatKt.access$toKotlinCode$2(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.MonthNameDirective) self).names;
        o0 = ((api.kotlinx.datetime.format.MonthNames) o0).getNames();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }
}
