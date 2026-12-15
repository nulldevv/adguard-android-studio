package lowered.kotlinx.datetime.internal.format.parser;

/** Parser.kt (kotlinx.datetime.internal.format.parser.Parser) */
public final class Parser {
    /** Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public Object commands;

    /** <init>(Lkotlinx/datetime/internal/format/parser/ParserStructure;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.Parser) self).commands = arg1;
        return;
    }

    /** box-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Lkotlinx/datetime/internal/format/parser/Parser; */
    public static Object box$u002dimpl(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.internal.format.parser.Parser.$allocate();
        ((api.kotlinx.datetime.internal.format.parser.Parser) o0).$init(arg1);
        return o0;
    }

    /** constructor-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object constructor$u002dimpl(Object commands) throws Throwable {
        Object o0 = null;
        o0 = "commands";
        api.kotlin.jvm.internal.Intrinsics.f(commands, o0);
        return commands;
    }

    /** equals-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/Object;)Z */
    public static int equals$u002dimpl(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.parser.Parser ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.parser.Parser.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.Parser) arg2).unbox$u002dimpl();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** equals-impl0(Lkotlinx/datetime/internal/format/parser/ParserStructure;Lkotlinx/datetime/internal/format/parser/ParserStructure;)Z */
    public static int equals$u002dimpl0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
        return iA0;
    }

    /** hashCode-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;)I */
    public static int hashCode$u002dimpl(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.lang.Object) arg1).$hashCode();
        return iA0;
    }

    /** match-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;I)Lkotlinx/datetime/internal/format/parser/Copyable; */
    public static Object match(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "initialContainer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o1).$init(arg3, arg1, arg4);
                    arg1 = new api.kotlinx.datetime.internal.format.parser.Parser$ParserState[] {(api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o1};
                    arg1 = api.n6.q.s(arg1);
                case 1:
                    arg3 = api.n6.q.M(arg1);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.internal.format.parser.Parser$ParserState.class);
                    if (arg3 != null) { block = 5; continue; }
                case 2:
                    iA0 = ((api.java.util.List) o0).size();
                    iA1 = 1;
                    if (iA0 <= iA1) { block = 4; continue; }
                case 3:
                    arg1 = api.kotlinx.datetime.internal.format.parser.Parser$match$u002dimpl$$inlined$sortByDescending$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.Parser$match$u002dimpl$$inlined$sortByDescending$1) arg1).$init();
                    api.n6.q.B(o0, arg1);
                case 4:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParseException.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getOutput();
                    oA3 = bridge.Runtime.cast(oA3, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.Copyable) oA3).copy();
                    oA3 = bridge.Runtime.cast(oA3, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    i1 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getInputPosition();
                    arg3 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getParserStructure();
                    o2 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getOperations();
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (i3 >= i2) { block = 12; continue; }
                case 7:
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getOperations();
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserOperation) o4).consume(oA3, arg2, i1);
                    i4 = (o1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i3 = i3 + 1;
                    block = 6; continue;
                case 9:
                    iA2 = (o1 instanceof api.kotlinx.datetime.internal.format.parser.ParseError ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.ParseError.class);
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Unexpected parse result: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    o2 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    i2 = ((api.java.util.List) o2).isEmpty();
                    if (i2 == 0) { block = 16; continue; }
                case 13:
                    iA2 = ((api.java.lang.CharSequence) arg2).length();
                    if (i1 != iA2) { block = 15; continue; }
                case 14:
                    return oA3;
                case 15:
                    arg3 = api.kotlinx.datetime.internal.format.parser.ParseError.$allocate();
                    oA3 = api.kotlinx.datetime.internal.format.parser.Parser$parse$1$3.INSTANCE;
                    ((api.kotlinx.datetime.internal.format.parser.ParseError) arg3).$init(i1, oA3);
                    ((api.java.util.List) o0).add(arg3);
                    block = 1; continue;
                case 16:
                    o2 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 + -1;
                    if (i2 < 0) { block = 1; continue; }
                case 17:
                    i3 = i2 + -1;
                    o4 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    o5 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    o2 = ((api.java.util.List) o5).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o4).$init(oA3, o2, i1);
                    ((api.java.util.List) arg1).add(o4);
                    if (i3 >= 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    i2 = i3;
                    block = 17; continue;
            }
        }
    }

    /** match-impl$default(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;IILjava/lang/Object;)Lkotlinx/datetime/internal/format/parser/Copyable; */
    public static Object match$u002dimpl$default(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = api.kotlinx.datetime.internal.format.parser.Parser.match(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** matchOrNull-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;I)Lkotlinx/datetime/internal/format/parser/Copyable; */
    public static Object matchOrNull(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "initialContainer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o0).$init(arg3, arg1, arg4);
                    arg1 = new api.kotlinx.datetime.internal.format.parser.Parser$ParserState[] {(api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o0};
                    arg1 = api.n6.q.s(arg1);
                case 1:
                    arg3 = api.n6.q.M(arg1);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlinx.datetime.internal.format.parser.Parser$ParserState.class);
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getOutput();
                    oA3 = bridge.Runtime.cast(oA3, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    oA3 = ((api.kotlinx.datetime.internal.format.parser.Copyable) oA3).copy();
                    oA3 = bridge.Runtime.cast(oA3, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    i0 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getInputPosition();
                    arg3 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) arg3).getParserStructure();
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getOperations();
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 10; continue; }
                case 5:
                    o3 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getOperations();
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    o0 = ((api.kotlinx.datetime.internal.format.parser.ParserOperation) o3).consume(oA3, arg2, i0);
                    i3 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i2 = i2 + 1;
                    block = 4; continue;
                case 7:
                    iA2 = (o0 instanceof api.kotlinx.datetime.internal.format.parser.ParseError ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Unexpected parse result: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 14; continue; }
                case 11:
                    iA2 = ((api.java.lang.CharSequence) arg2).length();
                    if (i0 != iA2) { block = 13; continue; }
                case 12:
                    return oA3;
                case 13:
                    arg3 = api.kotlinx.datetime.internal.format.parser.ParseError.$allocate();
                    oA3 = api.kotlinx.datetime.internal.format.parser.Parser$parse$1$3.INSTANCE;
                    ((api.kotlinx.datetime.internal.format.parser.ParseError) arg3).$init(i0, oA3);
                    block = 1; continue;
                case 14:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                    if (i1 < 0) { block = 1; continue; }
                case 15:
                    i2 = i1 + -1;
                    o3 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg3).getFollowedBy();
                    o1 = ((api.java.util.List) o4).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o3).$init(oA3, o1, i0);
                    ((api.java.util.List) arg1).add(o3);
                    if (i2 >= 0) { block = 17; continue; }
                case 16:
                    block = 1; continue;
                case 17:
                    i1 = i2;
                    block = 15; continue;
            }
        }
    }

    /** matchOrNull-impl$default(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;Lkotlinx/datetime/internal/format/parser/Copyable;IILjava/lang/Object;)Lkotlinx/datetime/internal/format/parser/Copyable; */
    public static Object matchOrNull$u002dimpl$default(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = api.kotlinx.datetime.internal.format.parser.Parser.matchOrNull(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** parse-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/lang/CharSequence;ILkotlinx/datetime/internal/format/parser/Copyable;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V */
    public static void parse(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o0).$init(arg4, arg1, arg3);
                    arg1 = new api.kotlinx.datetime.internal.format.parser.Parser$ParserState[] {(api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o0};
                    arg1 = api.n6.q.s(arg1);
                case 1:
                    oA2 = api.n6.q.M(arg1);
                    oA2 = bridge.Runtime.cast(oA2, api.kotlinx.datetime.internal.format.parser.Parser$ParserState.class);
                    if (oA2 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) oA2).getOutput();
                    arg4 = bridge.Runtime.cast(arg4, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.Copyable) arg4).copy();
                    arg4 = bridge.Runtime.cast(arg4, api.kotlinx.datetime.internal.format.parser.Copyable.class);
                    i0 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) oA2).getInputPosition();
                    oA2 = ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) oA2).getParserStructure();
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) oA2).getOperations();
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 10; continue; }
                case 5:
                    o3 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) oA2).getOperations();
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    o0 = ((api.kotlinx.datetime.internal.format.parser.ParserOperation) o3).consume(arg4, arg2, i0);
                    i3 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i2 = i2 + 1;
                    block = 4; continue;
                case 7:
                    arg3 = (o0 instanceof api.kotlinx.datetime.internal.format.parser.ParseError ? 1 : 0);
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.parser.ParseError.class);
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(o0);
                    block = 1; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA2 = "Unexpected parse result: ";
                    ((api.java.lang.StringBuilder) arg2).append(oA2);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) oA2).getFollowedBy();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    if (arg5 != 0) { block = 15; continue; }
                case 12:
                    arg3 = ((api.java.lang.CharSequence) arg2).length();
                    if (i0 != arg3) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA2 = api.kotlinx.datetime.internal.format.parser.ParseError.$allocate();
                    arg4 = api.kotlinx.datetime.internal.format.parser.Parser$parse$1$3.INSTANCE;
                    ((api.kotlinx.datetime.internal.format.parser.ParseError) oA2).$init(i0, arg4);
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(oA2);
                    block = 1; continue;
                case 15:
                    oA2 = api.java.lang.Integer.valueOf(i0);
                    ((api.kotlin.jvm.functions.Function2) arg7).invoke(oA2, arg4);
                    block = 1; continue;
                case 16:
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) oA2).getFollowedBy();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                    if (i1 < 0) { block = 1; continue; }
                case 17:
                    i2 = i1 + -1;
                    o3 = api.kotlinx.datetime.internal.format.parser.Parser$ParserState.$allocate();
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) oA2).getFollowedBy();
                    o1 = ((api.java.util.List) o4).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    ((api.kotlinx.datetime.internal.format.parser.Parser$ParserState) o3).$init(arg4, o1, i0);
                    ((api.java.util.List) arg1).add(o3);
                    if (i2 >= 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    i1 = i2;
                    block = 17; continue;
            }
        }
    }

    /** toString-impl(Lkotlinx/datetime/internal/format/parser/ParserStructure;)Ljava/lang/String; */
    public static Object toString$u002dimpl(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Parser(commands=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        iA0 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(iA0);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.parser.Parser) self).commands;
        iA1 = api.kotlinx.datetime.internal.format.parser.Parser.equals$u002dimpl(o0, arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.parser.Parser) self).commands;
        i0 = api.kotlinx.datetime.internal.format.parser.Parser.hashCode$u002dimpl(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.Parser) self).commands;
        o0 = api.kotlinx.datetime.internal.format.parser.Parser.toString$u002dimpl(o0);
        return o0;
    }

    /** unbox-impl()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object unbox$u002dimpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.Parser) self).commands;
        return o0;
    }
}
