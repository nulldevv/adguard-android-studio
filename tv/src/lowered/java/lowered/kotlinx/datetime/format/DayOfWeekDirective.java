package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.DayOfWeekDirective */
public final class DayOfWeekDirective {
    /** Lkotlinx/datetime/format/DayOfWeekNames; */
    public Object names;

    /** <init>(Lkotlinx/datetime/format/DayOfWeekNames;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "names";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlinx.datetime.format.DateFields.INSTANCE;
        o0 = ((api.kotlinx.datetime.format.DateFields) o0).getIsoDayOfWeek();
        o1 = ((api.kotlinx.datetime.format.DayOfWeekNames) arg1).getNames();
        o2 = "dayOfWeekName";
        ((api.kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) self).$init(o0, o1, o2);
        ((api.kotlinx.datetime.format.DayOfWeekDirective) self).names = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DayOfWeekDirective ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.DayOfWeekDirective) self).names;
                    o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) o0).getNames();
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DayOfWeekDirective.class);
                    arg1 = ((api.kotlinx.datetime.format.DayOfWeekDirective) arg1).names;
                    arg1 = ((api.kotlinx.datetime.format.DayOfWeekNames) arg1).getNames();
                    iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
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
        o1 = "dayOfWeek(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.format.DayOfWeekDirective) self).names;
        o1 = api.kotlinx.datetime.format.LocalDateFormatKt.access$toKotlinCode(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.DayOfWeekDirective) self).names;
        o0 = ((api.kotlinx.datetime.format.DayOfWeekNames) o0).getNames();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }
}
