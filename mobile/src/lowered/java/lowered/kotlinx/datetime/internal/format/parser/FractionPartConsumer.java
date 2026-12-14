package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.FractionPartConsumer */
public final class FractionPartConsumer {
    public int maxLength;
    public int minLength;
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;

    /** <init>(IILkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o1, arg4, o0);
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).minLength = arg1;
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).maxLength = arg2;
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).setter = arg3;
                    iA3 = 1;
                    arg4 = " for field ";
                    if (iA3 > arg1) { block = 9; continue; }
                case 4:
                    iA3 = 10;
                    if (arg1 >= iA3) { block = 9; continue; }
                case 5:
                    if (arg1 > arg2) { block = 8; continue; }
                case 6:
                    if (arg2 >= iA3) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Invalid maximum length ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    oA2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    oA2 = ": expected ";
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA1 = "..9";
                    ((api.java.lang.StringBuilder) arg3).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 9:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg3 = "Invalid minimum length ";
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    oA1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ": expected 1..9";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** consume(Ljava/lang/Object;Ljava/lang/CharSequence;II)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object consume(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = arg4 - arg3;
                    i1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).minLength;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits) arg1).$init(i1);
                    block = 5; continue;
                case 2:
                    i1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).maxLength;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits) arg1).$init(i1);
                    block = 5; continue;
                case 4:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).setter;
                    o2 = api.kotlinx.datetime.internal.DecimalFraction.$allocate();
                    iA2 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$parseAsciiInt(arg2, arg3, arg4);
                    ((api.kotlinx.datetime.internal.DecimalFraction) o2).$init(iA2, i0);
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$setWithoutReassigning(o1, arg1, o2);
                case 5:
                    return arg1;
            }
        }
    }
}
