package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure */
public final class ReducedIntFormatterStructure {
    public int base;
    public int digits;
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;

    /** <init>(Lkotlin/jvm/functions/Function1;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "number";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).number = arg1;
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits = arg2;
        ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).base = arg3;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = 0;
                    oA3 = null;
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).number;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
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
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure) self).digits;
                    i1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.max(arg3, i0);
                    o1 = "0";
                    o0 = api.V7.o.A(o1, i0);
                    i1 = 2;
                    o1 = new api.java.lang.CharSequence[i1];
                    ((Object[]) o1)[arg3] = o0;
                    arg3 = 1;
                    ((Object[]) o1)[arg3] = arg1;
                    api.V7.o.a(arg2, o1);
                    block = 6; continue;
                case 3:
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    oA3 = "+";
                    ((api.java.lang.Appendable) arg2).append(oA3);
                case 5:
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    ((api.java.lang.Appendable) arg2).append(arg1);
                case 6:
                    return;
            }
        }
    }
}
