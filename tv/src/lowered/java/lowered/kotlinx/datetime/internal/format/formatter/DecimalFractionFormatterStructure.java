package lowered.kotlinx.datetime.internal.format.formatter;

/** FormatterOperation.kt (kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) */
public final class DecimalFractionFormatterStructure {
    public int maxDigits;
    public int minDigits;
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;
    /** Ljava/util/List; */
    public Object zerosToAdd;

    /** <init>(Lkotlin/jvm/functions/Function1;IILjava/util/List;)V */
    public static void initialize(Object self, Object arg1, int minDigits, int maxDigits, Object zerosToAdd) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "number";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "zerosToAdd";
                    api.kotlin.jvm.internal.Intrinsics.f(zerosToAdd, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).number = arg1;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).minDigits = minDigits;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits = maxDigits;
                    ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).zerosToAdd = zerosToAdd;
                    iA1 = 1;
                    if (iA1 > minDigits) { block = 6; continue; }
                case 1:
                    iA1 = 10;
                    if (minDigits >= iA1) { block = 6; continue; }
                case 2:
                    if (minDigits > maxDigits) { block = 5; continue; }
                case 3:
                    if (maxDigits >= iA1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    zerosToAdd = "The maximum number of digits (";
                    ((api.java.lang.StringBuilder) arg1).append(zerosToAdd);
                    ((api.java.lang.StringBuilder) arg1).append(maxDigits);
                    oA3 = ") is not in range ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    ((api.java.lang.StringBuilder) arg1).append(minDigits);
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
                    ((api.java.lang.StringBuilder) arg1).append(minDigits);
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
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, oA3);
                    oA3 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).number;
                    obj = ((api.kotlin.jvm.functions.Function1) oA3).invoke(obj);
                    obj = bridge.Runtime.cast(obj, api.kotlinx.datetime.internal.DecimalFraction.class);
                    minusNotRequired = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    iA1 = ((api.kotlinx.datetime.internal.DecimalFraction) obj).fractionalPartWithNDigits(minusNotRequired);
                    minusNotRequired = 0;
                    oA3 = null;
                case 1:
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).minDigits;
                    i1 = i1 + minusNotRequired;
                    if (i0 <= i1) { block = 4; continue; }
                case 2:
                    o0 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i1 = minusNotRequired + 1;
                    i0 = ((int[]) o0)[i1];
                    i0 = iA1 % i0;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    minusNotRequired = i1;
                    block = 1; continue;
                case 4:
                    o0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).zerosToAdd;
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i1 = i1 - minusNotRequired;
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    if (minusNotRequired < i0) { block = 6; continue; }
                case 5:
                    minusNotRequired = minusNotRequired - i0;
                case 6:
                    i0 = ((api.kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure) self).maxDigits;
                    i0 = i0 - minusNotRequired;
                    o1 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    minusNotRequired = ((int[]) o1)[minusNotRequired];
                    iA1 = iA1 / minusNotRequired;
                    oA3 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    minusNotRequired = ((int[]) oA3)[i0];
                    iA1 = iA1 + minusNotRequired;
                    obj = api.java.lang.String.valueOf$2(iA1);
                    obj = ((api.java.lang.String) obj).substring(i2);
                    oA3 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(obj, oA3);
                    ((api.java.lang.Appendable) builder).append(obj);
                    return;
            }
        }
    }
}
