package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure */
public final class SignedIntFormatterStructure {
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;
    /** Ljava/lang/Integer; */
    public Object outputPlusOnExceededWidth;
    public int zeroPadding;

    /** <init>(Lkotlin/jvm/functions/Function1;ILjava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "number";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).number = arg1;
                    ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).zeroPadding = arg2;
                    ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).outputPlusOnExceededWidth = arg3;
                    arg1 = "The minimum number of digits (";
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    iA3 = 9;
                    if (arg2 > iA3) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg1 = ") exceeds the length of an Int";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg1 = ") is negative";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).number;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    if (iA1 >= 0) { block = 3; continue; }
                case 2:
                    iA1 = -iA1;
                case 3:
                    oA3 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).outputPlusOnExceededWidth;
                    if (oA3 == null) { block = 6; continue; }
                case 4:
                    oA3 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).outputPlusOnExceededWidth;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    arg3 = ((int[]) oA3)[i1];
                    if (iA1 < arg3) { block = 6; continue; }
                case 5:
                    arg3 = 43;
                    ((api.java.lang.StringBuilder) o0).append$3(arg3);
                case 6:
                    arg3 = api.java.lang.Math.abs(iA1);
                    o1 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i2 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).zeroPadding;
                    i3 = 1;
                    i2 = i2 - i3;
                    i1 = ((int[]) o1)[i2];
                    if (arg3 >= i1) { block = 10; continue; }
                case 7:
                    oA3 = "deleteCharAt(...)";
                    o1 = "append(...)";
                    if (iA1 < 0) { block = 9; continue; }
                case 8:
                    o2 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i3 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).zeroPadding;
                    i2 = ((int[]) o2)[i3];
                    iA1 = iA1 + i2;
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.java.lang.StringBuilder) o0).deleteCharAt(iA1);
                    api.kotlin.jvm.internal.p.f(arg1, oA3);
                    block = 11; continue;
                case 9:
                    o2 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    i4 = ((api.kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure) self).zeroPadding;
                    i2 = ((int[]) o2)[i4];
                    iA1 = iA1 - i2;
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).deleteCharAt(i3);
                    api.kotlin.jvm.internal.p.f(arg1, oA3);
                    block = 11; continue;
                case 10:
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                case 11:
                    ((api.java.lang.Appendable) arg2).append(o0);
                    return;
            }
        }
    }
}
