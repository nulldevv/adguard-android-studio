package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.ReducedIntConsumer */
public final class ReducedIntConsumer {
    public int base;
    public int baseFloor;
    public int baseMod;
    public int length;
    public int modulo;
    /** Lkotlinx/datetime/internal/format/parser/AssignableField; */
    public Object setter;

    /** <init>(ILkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;I)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.java.lang.Integer.valueOf(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).$init(o0, arg3, o1);
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).length = arg1;
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).setter = arg2;
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).base = arg4;
                    oA1 = api.kotlinx.datetime.internal.MathKt.getPOWERS_OF_TEN();
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).getLength();
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    arg1 = ((int[]) oA1)[iA2];
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).modulo = arg1;
                    arg1 = arg4 % arg1;
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).baseMod = arg1;
                    arg4 = arg4 - arg1;
                    ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).baseFloor = arg4;
                    oA1 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).getLength();
                    arg1 = ((api.java.lang.Integer) oA1).intValue();
                    iA2 = 1;
                    if (iA2 > arg1) { block = 3; continue; }
                case 1:
                    iA2 = 10;
                    if (arg1 >= iA2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    arg2 = "Invalid length for field ";
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.NumberConsumer) self).getWhatThisExpects();
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = ": ";
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).getLength();
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.java.lang.StringBuilder) oA1).append(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** consume(Ljava/lang/Object;Ljava/lang/CharSequence;II)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object consume(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    iA2 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$parseAsciiInt(arg2, arg3, arg4);
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).setter;
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).baseMod;
                    if (iA2 < arg4) { block = 3; continue; }
                case 1:
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).baseFloor;
                case 2:
                    arg4 = arg4 + iA2;
                    block = 4; continue;
                case 3:
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).baseFloor;
                    i0 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).modulo;
                    arg4 = arg4 + i0;
                    block = 2; continue;
                case 4:
                    arg2 = api.java.lang.Integer.valueOf(arg4);
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.access$setWithoutReassigning(oA3, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getBase()I */
    public static int getBase(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).base;
        return i0;
    }

    /** getLength()Ljava/lang/Integer; */
    public static Object getLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) self).length;
        o0 = api.java.lang.Integer.valueOf(i0);
        return o0;
    }
}
