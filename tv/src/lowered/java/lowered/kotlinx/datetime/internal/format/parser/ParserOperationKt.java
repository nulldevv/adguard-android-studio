package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.ParserOperationKt */
public final class ParserOperationKt {

    /** ReducedIntParser(IILkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object ReducedIntParser(int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i12 = 0, i14 = 0, i15 = 0, i17 = 0;
        o6 = arg3;
        o7 = arg4;
        o0 = "setter";
        api.kotlin.jvm.internal.p.f(o6, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(o7, o0);
        o8 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o9 = api.n6.q.m();
        o10 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o0 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
        o1 = api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer.$allocate();
        i2 = arg1;
        i3 = arg2;
        ((api.kotlinx.datetime.internal.format.parser.ReducedIntConsumer) o1).$init(i2, o6, o7, i3);
        o1 = api.n6.q.e(o1);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o0).$init(o1);
        o0 = api.n6.q.e(o0);
        o1 = api.n6.q.m();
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
        o3 = arg3;
        o4 = arg4;
        ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o0).$init(o1, o2, o3, o4, i5);
        o0 = api.n6.q.e(o14);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o13).$init(o0);
        i14 = 2;
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserOperation[i14];
        i15 = 0;
        o15 = null;
        ((Object[]) o0)[i15] = o12;
        i12 = 1;
        ((Object[]) o0)[i12] = o13;
        o0 = api.n6.q.p(o0);
        o1 = api.n6.q.m();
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
        o4 = arg4;
        o7 = o5;
        i5 = i17;
        ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o0).$init(o1, o2, o3, o4, i5);
        o0 = api.n6.q.e(o16);
        ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o6).$init(o0);
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserOperation[i14];
        ((Object[]) o0)[i15] = o7;
        ((Object[]) o0)[i12] = o6;
        o0 = api.n6.q.p(o0);
        o1 = api.n6.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o13).$init(o0, o1);
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o10, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o11, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o13};
        o0 = api.n6.q.p(o0);
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o8).$init(o9, o0);
        return o8;
    }

    /** SignedIntParser(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object SignedIntParser(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "setter";
                    api.kotlin.jvm.internal.p.f(arg4, o1);
                    o1 = "name";
                    api.kotlin.jvm.internal.p.f(arg5, o1);
                    i7 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    o1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt(o2, o3, o4, o5, o6, i7);
                    o1 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o1};
                    o1 = api.n6.q.s(o1);
                    if (arg6 == null) { block = 2; continue; }
                case 1:
                    i8 = 32;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = arg1;
                    o3 = arg6;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$default(o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.java.util.List) o1).add(arg1);
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    arg3 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    o2 = "+";
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) arg3).$init(o2);
                    o2 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    o9 = api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer.$allocate();
                    iA5 = ((api.java.lang.Integer) arg6).intValue();
                    iA5 = iA5 + i0;
                    o4 = api.java.lang.Integer.valueOf(iA5);
                    i8 = 0;
                    o8 = null;
                    o3 = o9;
                    o5 = arg2;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.kotlinx.datetime.internal.format.parser.UnsignedIntConsumer) o3).$init(o4, o5, o6, o7, i8);
                    arg2 = api.n6.q.e(o9);
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o2).$init(arg2);
                    iA1 = 2;
                    arg2 = new api.kotlinx.datetime.internal.format.parser.ParserOperation[iA1];
                    iA3 = 0;
                    arg4 = null;
                    ((Object[]) arg2)[iA3] = arg3;
                    ((Object[]) arg2)[i0] = o2;
                    arg2 = api.n6.q.p(arg2);
                    arg3 = api.n6.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(arg2, arg3);
                    ((api.java.util.List) o1).add(arg1);
                    block = 3; continue;
                case 2:
                    i8 = 32;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$default(o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.java.util.List) o1).add(arg1);
                case 3:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    arg2 = api.n6.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(arg2, o1);
                    return arg1;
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
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) oA4).Error$u002dRg3Co2E(arg4, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** spaceAndZeroPaddedUnsignedInt(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/String;Z)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object spaceAndZeroPaddedUnsignedInt(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "setter";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    i0 = 1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    block = 3; continue;
                case 2:
                    iA0 = i0;
                case 3:
                    iA0 = iA0 + arg6;
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.lang.Number) arg2).intValue();
                    if (arg6 == 0) { block = 7; continue; }
                case 5:
                    iA1 = iA1 + 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0x7fffffff;
                case 7:
                    if (arg3 == null) { block = 9; continue; }
                case 8:
                    iA2 = ((api.java.lang.Integer) arg3).intValue();
                    block = 10; continue;
                case 9:
                    iA2 = 0;
                    arg3 = null;
                case 10:
                    i1 = api.java.lang.Math.min(iA1, iA2);
                    if (iA0 < i1) { block = 12; continue; }
                case 11:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(arg6, arg4, arg5, iA0, iA1);
                    return arg1;
                case 12:
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(arg6, arg4, arg5, iA0, iA0);
                case 13:
                    o3 = " ";
                    if (iA0 >= i1) { block = 15; continue; }
                case 14:
                    o4 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o5 = api.n6.q.m();
                    iA0 = iA0 + 1;
                    o6 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(arg6, arg4, arg5, iA0, iA0);
                    o7 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o8 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o8).$init(o3);
                    o3 = api.n6.q.e(o8);
                    o8 = api.n6.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o7).$init(o3, o8);
                    o2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o7, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    o2 = api.n6.q.p(o2);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(o2);
                    o2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o6, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    o2 = api.n6.q.p(o2);
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o4).$init(o5, o2);
                    o2 = o4;
                    block = 13; continue;
                case 15:
                    if (iA2 <= iA1) { block = 17; continue; }
                case 16:
                    arg1 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    iA2 = iA2 - iA1;
                    arg2 = api.V7.o.A(o3, iA2);
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) arg1).$init(arg2);
                    arg2 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    arg1 = api.n6.q.e(arg1);
                    arg3 = api.n6.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2).$init(arg1, arg3);
                    arg1 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    arg1 = api.n6.q.p(arg1);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(arg1);
                    block = 20; continue;
                case 17:
                    if (iA2 != iA1) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o1 = api.n6.q.m();
                    iA2 = iA2 + i0;
                    arg2 = api.kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$numberOfRequiredLengths(arg6, arg4, arg5, iA2, iA1);
                    arg2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o2};
                    arg2 = api.n6.q.p(arg2);
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(o1, arg2);
                    o2 = arg1;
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
                    o0 = api.n6.q.c();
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
                    oA0 = api.n6.q.e(o8);
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o1).$init(oA0);
                    ((api.java.util.List) o0).add(o1);
                    oA0 = api.n6.q.a(o0);
                    arg2 = api.n6.q.m();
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
