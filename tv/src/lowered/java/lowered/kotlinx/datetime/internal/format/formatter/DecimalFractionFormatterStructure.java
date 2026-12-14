package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure */
public final class DecimalFractionFormatterStructure {
    public int maxDigits;
    public int minDigits;
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;
    /** Ljava/util/List; */
    public Object zerosToAdd;

    /** <init>(Lkotlin/jvm/functions/Function1;IILjava/util/List;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "number";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "zerosToAdd";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).number = arg1;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).minDigits = arg2;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits = arg3;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).zerosToAdd = arg4;
                    iA1 = 1;
                    if (iA1 > arg2) { block = 6; continue; }
                case 1:
                    iA1 = 10;
                    if (arg2 >= iA1) { block = 6; continue; }
                case 2:
                    if (arg2 > arg3) { block = 5; continue; }
                case 3:
                    if (arg3 >= iA1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg4 = "The maximum number of digits (";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    oA3 = ") is not in range ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA2 = "..9";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA3 = "The minimum number of digits (";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA2 = ") is not in range 1..9";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "builder";
                    api.kotlin.jvm.internal.p.f(arg2, oA3);
                    oA3 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).number;
                    arg1 = ((api.kotlin.jvm.functions.Function1) oA3).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.DecimalFraction.class);
                    arg3 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    iA1 = ((api.kotlinx.datetime.internal.DecimalFraction) arg1).fractionalPartWithNDigits(arg3);
                    arg3 = 0;
                    oA3 = null;
                case 1:
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).minDigits;
                    i1 = i1 + arg3;
                    if (i0 <= i1) { block = 4; continue; }
                case 2:
                    o0 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i1 = arg3 + 1;
                    i0 = ((int[]) o0)[i1];
                    i0 = iA1 % i0;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg3 = i1;
                    block = 1; continue;
                case 4:
                    o0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).zerosToAdd;
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i1 = i1 - arg3;
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    if (arg3 < i0) { block = 6; continue; }
                case 5:
                    arg3 = arg3 - i0;
                case 6:
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i0 = i0 - arg3;
                    o1 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    arg3 = ((int[]) o1)[arg3];
                    iA1 = iA1 / arg3;
                    oA3 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    arg3 = ((int[]) oA3)[i0];
                    iA1 = iA1 + arg3;
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    arg1 = ((api.java.lang.String) arg1).substring(i2);
                    oA3 = "substring(...)";
                    api.kotlin.jvm.internal.p.e(arg1, oA3);
                    ((api.java.lang.Appendable) arg2).append(arg1);
                    return;
            }
        }
    }
}
