package lowered.kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt (kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) */
public final class UnsignedIntConsumer {
    /** Ljava/lang/Integer; */
    public Object maxLength;
    /** Ljava/lang/Integer; */
    public Object minLength;
    public boolean multiplyByMinus1;
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object minLength, Object maxLength, Object setter, Object name, int multiplyByMinus1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.Intrinsics.f(setter, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(minLength, maxLength);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = minLength;
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o0, name, o1);
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength = minLength;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength = maxLength;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).setter = setter;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).multiplyByMinus1 = multiplyByMinus1;
                    minLength = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    if (minLength == null) { block = 7; continue; }
                case 4:
                    minLength = api.H6.PrimitiveRanges$h.$allocate();
                    iA2 = 1;
                    iA3 = 9;
                    ((api.H6.PrimitiveRanges$h) minLength).$init(iA2, iA3);
                    maxLength = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    iA2 = ((api.java.lang.Integer) maxLength).intValue();
                    iA1 = ((api.H6.PrimitiveRanges$h) minLength).h(iA2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    minLength = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) minLength).$init();
                    maxLength = "Invalid length for field ";
                    ((api.java.lang.StringBuilder) minLength).append(maxLength);
                    maxLength = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) minLength).append(maxLength);
                    maxLength = ": ";
                    ((api.java.lang.StringBuilder) minLength).append(maxLength);
                    maxLength = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    ((api.java.lang.StringBuilder) minLength).append$2(maxLength);
                    minLength = ((api.java.lang.StringBuilder) minLength).$toString();
                    maxLength = api.java.lang.IllegalArgumentException.$allocate();
                    minLength = ((api.java.lang.Object) minLength).$toString();
                    ((api.java.lang.IllegalArgumentException) maxLength).$init(minLength);
                    throw (Throwable) maxLength;
                case 7:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA5 = null;
                case 2:
                    i5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o0).$init(o1, o2, o3, o4, i5);
                    return;
            }
        }
    }

    /** consume(Ljava/lang/Object;Ljava/lang/CharSequence;II)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object consume(Object self, Object storage, Object input, int start, int end) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = end - start;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 <= i0) { block = 3; continue; }
                case 2:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits.$allocate();
                    input = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength;
                    iA2 = ((api.java.lang.Integer) input).intValue();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits) storage).$init(iA2);
                    block = 11; continue;
                case 3:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i1 = end - start;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits.$allocate();
                    input = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength;
                    iA2 = ((api.java.lang.Integer) input).intValue();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits) storage).$init(iA2);
                    block = 11; continue;
                case 6:
                    input = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$parseAsciiIntOrNull(input, start, end);
                    if (input != null) { block = 8; continue; }
                case 7:
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt.INSTANCE;
                    block = 11; continue;
                case 8:
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).setter;
                    end = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).multiplyByMinus1;
                    iA2 = ((api.java.lang.Integer) input).intValue();
                    if (end == 0) { block = 10; continue; }
                case 9:
                    iA2 = -iA2;
                case 10:
                    input = api.java.lang.Integer.valueOf(iA2);
                    storage = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$setWithoutReassigning(oA3, storage, input);
                case 11:
                    return storage;
            }
        }
    }
}
