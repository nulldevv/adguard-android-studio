package lowered.kotlinx.datetime.internal.format.parser;

/** ParseResult.kt (kotlinx.datetime.internal.format.parser.ParseResult) */
public final class ParseResult {
    /** Lkotlinx/datetime/internal/format/parser/ParseResult$Companion; */
    public static Object Companion;
    /** Ljava/lang/Object; */
    public Object value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.kotlinx.datetime.internal.format.parser.ParseResult$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.kotlinx.datetime.internal.format.parser.ParseResult$Companion) o0).$init(o1);
        api.kotlinx.datetime.internal.format.parser.ParseResult.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value = arg1;
        return;
    }

    /** access$constructor-impl(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object access$constructor$u002dimpl(Object arg1) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.parser.ParseResult.constructor$u002dimpl(arg1);
        return arg1;
    }

    /** box-impl(Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/ParseResult; */
    public static Object box$u002dimpl(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.internal.format.parser.ParseResult.$allocate();
        ((api.kotlinx.datetime.internal.format.parser.ParseResult) o0).$init(arg1);
        return o0;
    }

    /** constructor-impl(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object constructor$u002dimpl(Object value) throws Throwable {
        return value;
    }

    /** equals-impl(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int equals$u002dimpl(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.parser.ParseResult ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.parser.ParseResult.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) arg2).unbox$u002dimpl();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** equals-impl0(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int equals$u002dimpl0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
        return iA0;
    }

    /** hashCode-impl(Ljava/lang/Object;)I */
    public static int hashCode$u002dimpl(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.lang.Object) arg1).$hashCode();
        return iA0;
    }

    /** match-impl(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object match(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onSuccess";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "onFailure";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.kotlinx.datetime.internal.format.parser.ParseError ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                case 4:
                    return arg1;
                case 5:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unexpected parse result: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** toString-impl(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object toString$u002dimpl(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ParseResult(value=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        iA0 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value;
        iA1 = api.kotlinx.datetime.internal.format.parser.ParseResult.equals$u002dimpl(o0, arg1);
        return iA1;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value;
        i0 = api.kotlinx.datetime.internal.format.parser.ParseResult.hashCode$u002dimpl(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value;
        o0 = api.kotlinx.datetime.internal.format.parser.ParseResult.toString$u002dimpl(o0);
        return o0;
    }

    /** unbox-impl()Ljava/lang/Object; */
    public static Object unbox$u002dimpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.ParseResult) self).value;
        return o0;
    }
}
