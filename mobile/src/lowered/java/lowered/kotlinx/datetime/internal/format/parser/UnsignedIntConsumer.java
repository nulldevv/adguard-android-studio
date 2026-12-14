package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.UnsignedIntConsumer */
public final class UnsignedIntConsumer {
    /** Ljava/lang/Integer; */
    public Object maxLength;
    /** Ljava/lang/Integer; */
    public Object minLength;
    public boolean multiplyByMinus1;
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;

    /** <init>(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o0, arg4, o1);
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength = arg1;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength = arg2;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).setter = arg3;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).multiplyByMinus1 = arg5;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    arg1 = api.z7.h.$allocate();
                    iA2 = 1;
                    iA3 = 9;
                    ((api.z7.h) arg1).$init(iA2, iA3);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    iA1 = ((api.z7.h) arg1).h(iA2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Invalid length for field ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getLength();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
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
    public static Object consume(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = arg4 - arg3;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits.$allocate();
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).maxLength;
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits) arg1).$init(iA2);
                    block = 11; continue;
                case 3:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i1 = arg4 - arg3;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits.$allocate();
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).minLength;
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits) arg1).$init(iA2);
                    block = 11; continue;
                case 6:
                    arg2 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$parseAsciiIntOrNull(arg2, arg3, arg4);
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt.INSTANCE;
                    block = 11; continue;
                case 8:
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).setter;
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) self).multiplyByMinus1;
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    if (arg4 == 0) { block = 10; continue; }
                case 9:
                    iA2 = -iA2;
                case 10:
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$setWithoutReassigning(oA3, arg1, arg2);
                case 11:
                    return arg1;
            }
        }
    }
}
