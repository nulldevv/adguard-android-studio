package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.NumberConsumerKt */
public final class NumberConsumerKt {

    /** access$parseAsciiInt(Ljava/lang/CharSequence;II)I */
    public static int access$parseAsciiInt(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.parseAsciiInt(arg1, arg2, arg3);
        return iA0;
    }

    /** access$parseAsciiIntOrNull(Ljava/lang/CharSequence;II)Ljava/lang/Integer; */
    public static Object access$parseAsciiIntOrNull(Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.parseAsciiIntOrNull(arg1, arg2, arg3);
        return arg1;
    }

    /** access$setWithoutReassigning(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object access$setWithoutReassigning(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.parser.NumberConsumerKt.setWithoutReassigning(arg1, arg2, arg3);
        return arg1;
    }

    /** parseAsciiInt(Ljava/lang/CharSequence;II)I */
    public static int parseAsciiInt(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i0 = i0 * 10;
                    i1 = api.kotlinx.datetime.internal.UtilKt.asciiDigitToInt(i1);
                    i0 = i0 + i1;
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** parseAsciiIntOrNull(Ljava/lang/CharSequence;II)Ljava/lang/Integer; */
    public static Object parseAsciiIntOrNull(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg2 >= arg3) { block = 5; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i0 = i0 * 10;
                    i1 = api.kotlinx.datetime.internal.UtilKt.asciiDigitToInt(i1);
                    i0 = i0 + i1;
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = api.java.lang.Integer.valueOf(i0);
                    return arg1;
            }
        }
    }

    /** setWithoutReassigning(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError; */
    public static Object setWithoutReassigning(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.AssignableField) arg1).trySetWithoutReassigning(arg2, arg3);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg2 = api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$Conflicting.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberConsumptionError$Conflicting) arg2).$init(arg1);
                    return arg2;
            }
        }
    }
}
