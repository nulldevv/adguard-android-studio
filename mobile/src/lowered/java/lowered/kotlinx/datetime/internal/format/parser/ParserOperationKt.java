package lowered.kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt (kotlinx.datetime.internal.format.parser.ParserOperationKt) */
public final class ParserOperationKt {

    /** ReducedIntParser(IILkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object ReducedIntParser(int digits, int base, Object setter, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i12 = 0, i14 = 0, i15 = 0, i17 = 0;
        o6 = setter;
        o7 = name;
        o0 = "setter";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o8 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o9 = api.f7.q.m();
        o10 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o0 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
        o1 = api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer.$allocate();
        i2 = digits;
        i3 = base;
        ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) o1).$init(i2, o6, o7, i3);
        o1 = api.f7.q.e(o1);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o0).$init(o1);
        o0 = api.f7.q.e(o0);
        o1 = api.f7.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o10).$init(o0, o1);
        o11 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o12 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
        o0 = "+";
        ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o12).$init(o0);
        o13 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
        o14 = api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer.$allocate();
        i2 = 0;
        o2 = null;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        o0 = o14;
        o3 = setter;
        o4 = name;
        ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o0).$init(o1, o2, o3, o4, i5);
        o0 = api.f7.q.e(o14);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o13).$init(o0);
        i14 = 2;
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserOperation[i14];
        i15 = 0;
        o15 = null;
        ((Object[]) o0)[i15] = o12;
        i12 = 1;
        ((Object[]) o0)[i12] = o13;
        o0 = api.f7.q.p(o0);
        o1 = api.f7.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o11).$init(o0, o1);
        o13 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o5 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
        o0 = "-";
        ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o5).$init(o0);
        o4 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
        o16 = api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer.$allocate();
        i17 = 1;
        i1 = 0;
        o1 = null;
        o0 = o16;
        o6 = o4;
        o4 = name;
        o7 = o5;
        i5 = i17;
        ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o0).$init(o1, o2, o3, o4, i5);
        o0 = api.f7.q.e(o16);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o6).$init(o0);
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserOperation[i14];
        ((Object[]) o0)[i15] = o7;
        ((Object[]) o0)[i12] = o6;
        o0 = api.f7.q.p(o0);
        o1 = api.f7.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o13).$init(o0, o1);
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o10, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o11, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o13};
        o0 = api.f7.q.p(o0);
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o8).$init(o9, o0);
        return o8;
    }

    /** SignedIntParser(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object SignedIntParser(Object minDigits, Object maxDigits, Object spacePadding, Object setter, Object name, Object plusOnExceedsWidth) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "setter";
                    api.kotlin.jvm.internal.Intrinsics.g(setter, o1);
                    o1 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o1);
                    i7 = 1;
                    o2 = minDigits;
                    o3 = maxDigits;
                    o4 = spacePadding;
                    o5 = setter;
                    o6 = name;
                    o1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt(o2, o3, o4, o5, o6, i7);
                    o1 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o1};
                    o1 = api.f7.q.s(o1);
                    if (plusOnExceedsWidth == null) { block = 2; continue; }
                case 1:
                    i8 = 32;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = minDigits;
                    o3 = plusOnExceedsWidth;
                    o4 = spacePadding;
                    o5 = setter;
                    o6 = name;
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$default(o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.java.util.List) o1).add(minDigits);
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    spacePadding = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    o2 = "+";
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) spacePadding).$init(o2);
                    o2 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    o9 = api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer.$allocate();
                    iA5 = ((api.java.lang.Integer) plusOnExceedsWidth).intValue();
                    iA5 = iA5 + i0;
                    o4 = api.java.lang.Integer.valueOf(iA5);
                    i8 = 0;
                    o8 = null;
                    o3 = o9;
                    o5 = maxDigits;
                    o6 = setter;
                    o7 = name;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o3).$init(o4, o5, o6, o7, i8);
                    maxDigits = api.f7.q.e(o9);
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o2).$init(maxDigits);
                    iA1 = 2;
                    maxDigits = new api.kotlinx.datetime.internal.format.parser.ParserOperation[iA1];
                    iA3 = 0;
                    setter = null;
                    ((Object[]) maxDigits)[iA3] = spacePadding;
                    ((Object[]) maxDigits)[i0] = o2;
                    maxDigits = api.f7.q.p(maxDigits);
                    spacePadding = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) minDigits).$init(maxDigits, spacePadding);
                    ((api.java.util.List) o1).add(minDigits);
                    block = 3; continue;
                case 2:
                    i8 = 32;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = minDigits;
                    o3 = maxDigits;
                    o4 = spacePadding;
                    o5 = setter;
                    o6 = name;
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$default(o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.java.util.List) o1).add(minDigits);
                case 3:
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    maxDigits = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) minDigits).$init(maxDigits, o1);
                    return minDigits;
            }
        }
    }

    /** access$setWithoutReassigning(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;II)Ljava/lang/Object; */
    public static Object access$setWithoutReassigning(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.setWithoutReassigning(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** setWithoutReassigning(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;II)Ljava/lang/Object; */
    public static Object setWithoutReassigning(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.AssignableField) arg1).trySetWithoutReassigning(arg2, arg3);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) arg1).Ok$u002dQi1bsqg(arg5);
                    block = 3; continue;
                case 2:
                    oA4 = api.kotlinx.datetime.internal.format.parser.ParseResult.Companion;
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1) o0).$init(arg2, arg3, arg1);
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) oA4).Error(arg4, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** spaceAndZeroPaddedUnsignedInt(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object spaceAndZeroPaddedUnsignedInt(Object minDigits, Object maxDigits, Object spacePadding, Object setter, Object name, int withMinus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.Intrinsics.g(setter, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    i0 = 1;
                    if (minDigits == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Integer) minDigits).intValue();
                    block = 3; continue;
                case 2:
                    iA0 = i0;
                case 3:
                    iA0 = iA0 + withMinus;
                    if (maxDigits == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.lang.Number) maxDigits).intValue();
                    if (withMinus == 0) { block = 7; continue; }
                case 5:
                    iA1 = iA1 + 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0x7fffffff;
                case 7:
                    if (spacePadding == null) { block = 9; continue; }
                case 8:
                    iA2 = ((api.java.lang.Integer) spacePadding).intValue();
                    block = 10; continue;
                case 9:
                    iA2 = 0;
                    spacePadding = null;
                case 10:
                    i1 = api.java.lang.Math.min(iA1, iA2);
                    if (iA0 < i1) { block = 12; continue; }
                case 11:
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(withMinus, setter, name, iA0, iA1);
                    return minDigits;
                case 12:
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(withMinus, setter, name, iA0, iA0);
                case 13:
                    o3 = " ";
                    if (iA0 >= i1) { block = 15; continue; }
                case 14:
                    o4 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o5 = api.f7.q.m();
                    iA0 = iA0 + 1;
                    o6 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(withMinus, setter, name, iA0, iA0);
                    o7 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o8 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o8).$init(o3);
                    o3 = api.f7.q.e(o8);
                    o8 = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o7).$init(o3, o8);
                    o2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o7, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    o2 = api.f7.q.p(o2);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(o2);
                    o2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o6, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    o2 = api.f7.q.p(o2);
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o4).$init(o5, o2);
                    o2 = o4;
                    block = 13; continue;
                case 15:
                    if (iA2 <= iA1) { block = 17; continue; }
                case 16:
                    minDigits = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    iA2 = iA2 - iA1;
                    maxDigits = api.N8.o.A(o3, iA2);
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) minDigits).$init(maxDigits);
                    maxDigits = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    minDigits = api.f7.q.e(minDigits);
                    spacePadding = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) maxDigits).$init(minDigits, spacePadding);
                    minDigits = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) maxDigits, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    minDigits = api.f7.q.p(minDigits);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(minDigits);
                    block = 20; continue;
                case 17:
                    if (iA2 != iA1) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    minDigits = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o1 = api.f7.q.m();
                    iA2 = iA2 + i0;
                    maxDigits = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(withMinus, setter, name, iA2, iA1);
                    maxDigits = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) maxDigits, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    maxDigits = api.f7.q.p(maxDigits);
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) minDigits).$init(o1, maxDigits);
                    o2 = minDigits;
                case 20:
                    return o2;
            }
        }
    }

    /** spaceAndZeroPaddedUnsignedInt$default(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;ZILjava/lang/Object;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object spaceAndZeroPaddedUnsignedInt$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 32;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg6 = 0;
                    oA5 = null;
                case 2:
                    i5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt(o0, o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(ZLkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;II)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(int arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA0 = null;
        int i0 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + 1;
                    if (arg5 < i0) { block = 4; continue; }
                case 1:
                    o0 = api.f7.q.c();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    o2 = "-";
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o1).$init(o2);
                    ((api.java.util.List) o0).add(o1);
                case 3:
                    o1 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    o8 = api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer.$allocate();
                    arg4 = arg4 - arg1;
                    o3 = api.java.lang.Integer.valueOf(arg4);
                    arg5 = arg5 - arg1;
                    o4 = api.java.lang.Integer.valueOf(arg5);
                    o2 = o8;
                    o5 = arg2;
                    o6 = arg3;
                    i7 = arg1;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o2).$init(o3, o4, o5, o6, i7);
                    oA0 = api.f7.q.e(o8);
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o1).$init(oA0);
                    ((api.java.util.List) o0).add(o1);
                    oA0 = api.f7.q.a(o0);
                    arg2 = api.f7.q.m();
                    arg3 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).$init(oA0, arg2);
                    return arg3;
                case 4:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Check failed.";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) oA0).$init(arg2);
                    throw (Throwable) oA0;
            }
        }
    }
}
