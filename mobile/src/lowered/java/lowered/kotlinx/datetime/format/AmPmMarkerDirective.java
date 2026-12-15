package lowered.kotlinx.datetime.format;

/** LocalTimeFormat.kt (kotlinx.datetime.format.AmPmMarkerDirective) */
public final class AmPmMarkerDirective {
    public String amString;
    public String pmString;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object amString, Object pmString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "amString";
        api.kotlin.jvm.internal.Intrinsics.g(amString, o0);
        o0 = "pmString";
        api.kotlin.jvm.internal.Intrinsics.g(pmString, o0);
        o0 = api.kotlinx.datetime.format.TimeFields.INSTANCE;
        o0 = ((api.kotlinx.datetime.format.TimeFields) o0).getAmPm();
        o1 = api.kotlinx.datetime.format.AmPmMarker.AM;
        o1 = api.e7.Tuples$t.a(o1, amString);
        o2 = api.kotlinx.datetime.format.AmPmMarker.PM;
        o2 = api.e7.Tuples$t.a(o2, pmString);
        o1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o2};
        o1 = api.f7.L.k(o1);
        o2 = "AM/PM marker";
        ((api.kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective) self).$init(o0, o1, o2);
        ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).amString = amString;
        ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).pmString = pmString;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.format.AmPmMarkerDirective ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).amString;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.AmPmMarkerDirective.class);
                    o1 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) other).amString;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).pmString;
                    other = ((api.kotlinx.datetime.format.AmPmMarkerDirective) other).pmString;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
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
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "amPmMarker(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).amString;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).pmString;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).amString;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.kotlinx.datetime.format.AmPmMarkerDirective) self).pmString;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }
}
