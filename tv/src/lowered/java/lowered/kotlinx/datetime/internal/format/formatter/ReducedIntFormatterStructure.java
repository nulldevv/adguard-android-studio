package lowered.kotlinx.datetime.internal.format.formatter;

/** FormatterOperation.kt (kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) */
public final class ReducedIntFormatterStructure {
    public int base;
    public int digits;
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;

    /** <init>(Lkotlin/jvm/functions/Function1;II)V */
    public static void initialize(Object self, Object number, int digits, int base) throws Throwable {
        Object o0 = null;
        o0 = "number";
        api.kotlin.jvm.internal.Intrinsics.f(number, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).number = number;
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits = digits;
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).base = base;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    minusNotRequired = 0;
                    oA3 = null;
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).number;
                    obj = ((api.kotlin.jvm.functions.Function1) o0).invoke(obj);
                    obj = bridge.Runtime.cast(obj, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) obj).intValue();
                    o0 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits;
                    i0 = ((int[]) o0)[i1];
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).base;
                    i1 = iA1 - i1;
                    if (i1 < 0) { block = 3; continue; }
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits;
                    i0 = ((int[]) o0)[i1];
                    iA1 = iA1 % i0;
                    obj = api.java.lang.String.valueOf$2(iA1);
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits;
                    i1 = ((api.java.lang.String) obj).length();
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.max(minusNotRequired, i0);
                    o1 = "0";
                    o0 = api.V7.o.A(o1, i0);
                    i1 = 2;
                    o1 = new api.java.lang.CharSequence[i1];
                    ((Object[]) o1)[minusNotRequired] = o0;
                    minusNotRequired = 1;
                    ((Object[]) o1)[minusNotRequired] = obj;
                    api.V7.o.a(builder, o1);
                    block = 6; continue;
                case 3:
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    oA3 = "+";
                    ((api.java.lang.Appendable) builder).append(oA3);
                case 5:
                    obj = api.java.lang.String.valueOf$2(iA1);
                    ((api.java.lang.Appendable) builder).append(obj);
                case 6:
                    return;
            }
        }
    }
}
