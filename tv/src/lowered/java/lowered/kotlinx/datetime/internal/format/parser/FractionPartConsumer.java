package lowered.kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt (kotlinx.datetime.internal.format.parser.FractionPartConsumer) */
public final class FractionPartConsumer {
    public int maxLength;
    public int minLength;
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;

    /** <init>(IILkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)V */
    public static void initialize(Object self, int minLength, int maxLength, Object setter, Object name) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.Intrinsics.f(setter, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    i0 = 0;
                    o0 = null;
                    if (minLength != maxLength) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.Integer.valueOf(minLength);
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o1, name, o0);
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).minLength = minLength;
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).maxLength = maxLength;
                    ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).setter = setter;
                    iA3 = 1;
                    name = " for field ";
                    if (iA3 > minLength) { block = 9; continue; }
                case 4:
                    iA3 = 10;
                    if (minLength >= iA3) { block = 9; continue; }
                case 5:
                    if (minLength > maxLength) { block = 8; continue; }
                case 6:
                    if (maxLength >= iA3) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    setter = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) setter).$init();
                    o0 = "Invalid maximum length ";
                    ((api.java.lang.StringBuilder) setter).append(o0);
                    ((api.java.lang.StringBuilder) setter).append(maxLength);
                    ((api.java.lang.StringBuilder) setter).append(name);
                    oA2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) setter).append(oA2);
                    oA2 = ": expected ";
                    ((api.java.lang.StringBuilder) setter).append(oA2);
                    ((api.java.lang.StringBuilder) setter).append(minLength);
                    oA1 = "..9";
                    ((api.java.lang.StringBuilder) setter).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) setter).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 9:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    setter = "Invalid minimum length ";
                    ((api.java.lang.StringBuilder) oA2).append(setter);
                    ((api.java.lang.StringBuilder) oA2).append(minLength);
                    ((api.java.lang.StringBuilder) oA2).append(name);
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
    public static Object consume(Object self, Object storage, Object input, int start, int end) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, o0);
                    i0 = end - start;
                    i1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).minLength;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits) storage).$init(i1);
                    block = 5; continue;
                case 2:
                    i1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).maxLength;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits) storage).$init(i1);
                    block = 5; continue;
                case 4:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.FractionPartConsumer) self).setter;
                    o2 = api.kotlinx.datetime.internal.DecimalFraction.$allocate();
                    iA2 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$parseAsciiInt(input, start, end);
                    ((api.kotlinx.datetime.internal.DecimalFraction) o2).$init(iA2, i0);
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$setWithoutReassigning(o1, storage, o2);
                case 5:
                    return storage;
            }
        }
    }
}
