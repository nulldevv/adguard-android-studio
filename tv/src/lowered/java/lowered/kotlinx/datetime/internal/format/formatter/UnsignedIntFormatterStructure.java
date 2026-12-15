package lowered.kotlinx.datetime.internal.format.formatter;

/** FormatterOperation.kt (kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure) */
public final class UnsignedIntFormatterStructure {
    /** Lkotlin/jvm/functions/Function1; */
    public Object number;
    public int zeroPadding;

    /** <init>(Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize(Object self, Object arg1, int zeroPadding) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "number";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure) self).number = arg1;
                    ((api.kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure) self).zeroPadding = zeroPadding;
                    arg1 = "The minimum number of digits (";
                    if (zeroPadding < 0) { block = 4; continue; }
                case 1:
                    i0 = 9;
                    if (zeroPadding > i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(zeroPadding);
                    arg1 = ") exceeds the length of an Int";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(zeroPadding);
                    arg1 = ") is negative";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, oA3);
                    oA3 = ((api.kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure) self).number;
                    obj = ((api.kotlin.jvm.functions.Function1) oA3).invoke(obj);
                    obj = bridge.Runtime.cast(obj, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) obj).intValue();
                    obj = api.java.lang.String.valueOf$2(iA1);
                    minusNotRequired = ((api.kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure) self).zeroPadding;
                    i0 = ((api.java.lang.String) obj).length();
                    minusNotRequired = minusNotRequired - i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= minusNotRequired) { block = 3; continue; }
                case 2:
                    i1 = 48;
                    ((api.java.lang.Appendable) builder).append(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.lang.Appendable) builder).append(obj);
                    return;
            }
        }
    }
}
