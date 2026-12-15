package lowered.kotlinx.datetime.internal.format.parser;

/** Parser.kt (kotlinx.datetime.internal.format.parser.ParserKt) */
public final class ParserKt {

    /** access$formatError(Ljava/util/List;)Ljava/lang/String; */
    public static Object access$formatError(Object arg1) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.parser.ParserKt.formatError(arg1);
        return arg1;
    }

    /** concat(Ljava/util/List;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object concat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o1 = api.f7.q.m();
                    o2 = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(o1, o2);
                    i1 = ((api.java.util.List) arg1).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) arg1).listIterator(i1);
                case 2:
                    i1 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.ListIterator) arg1).previous();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat$append(o1, o0);
                    block = 2; continue;
                case 4:
                    arg1 = api.f7.q.m();
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat$simplify(o0, arg1);
                    return arg1;
            }
        }
    }

    /** concat$append(Lkotlinx/datetime/internal/format/parser/ParserStructure;Lkotlinx/datetime/internal/format/parser/ParserStructure;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object concat$append(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getFollowedBy();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getOperations();
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2).getOperations();
                    arg1 = api.f7.q.H0(arg1, o1);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2).getFollowedBy();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(arg1, arg2);
                    block = 6; continue;
                case 2:
                    o0 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getOperations();
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getFollowedBy();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat$append(o2, arg2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(o0, o1);
                    o0 = arg1;
                case 6:
                    return o0;
            }
        }
    }

    /** concat$simplify(Lkotlinx/datetime/internal/format/parser/ParserStructure;Ljava/util/List;)Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object concat$simplify(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = api.f7.q.b1(arg2);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getOperations();
                    o1 = ((api.java.util.List) o1).iterator();
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    i5 = (o4 instanceof api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.class);
                    o4 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o4).getConsumers();
                    ((api.java.util.List) o3).addAll(o4);
                    block = 1; continue;
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.class);
                    o3 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o4).getConsumers();
                    o3 = api.f7.q.b1(o3);
                    block = 1; continue;
                case 6:
                    i5 = (o4 instanceof api.kotlinx.datetime.internal.format.parser.UnconditionalModification ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg2).add(o4);
                    block = 1; continue;
                case 8:
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o5 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o5).$init(o3);
                    ((api.java.util.List) o0).add(o5);
                    o3 = o2;
                case 10:
                    ((api.java.util.List) o0).add(o4);
                    block = 1; continue;
                case 11:
                    arg1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).getFollowedBy();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat$simplify(o2, arg2);
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o2).getOperations();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o2).getFollowedBy();
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    o4 = api.f7.q.e(o2);
                    block = 17; continue;
                case 16:
                    o4 = api.f7.q.e(o2);
                case 17:
                    api.f7.q.C(o1, o4);
                    block = 12; continue;
                case 18:
                    iA0 = ((api.java.util.Collection) o1).isEmpty();
                    if (iA0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o1 = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(arg2, o1);
                    o1 = api.f7.q.e(arg1);
                case 20:
                    if (o3 != null) { block = 22; continue; }
                case 21:
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(o0, o1);
                    block = 39; continue;
                case 22:
                    iA0 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (iA0 == 0) { block = 25; continue; }
                case 23:
                    iA0 = ((api.java.util.Collection) o1).isEmpty();
                    if (iA0 == 0) { block = 25; continue; }
                case 24:
                    block = 38; continue;
                case 25:
                    arg1 = ((api.java.lang.Iterable) o1).iterator();
                case 26:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 38; continue; }
                case 27:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2).getOperations();
                    arg2 = api.f7.q.n0(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    if (arg2 == null) { block = 26; continue; }
                case 28:
                    iA1 = (arg2 instanceof api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation ? 1 : 0);
                    i2 = 1;
                    if (iA1 != i2) { block = 26; continue; }
                case 29:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA1 = 10;
                    iA1 = api.f7.q.x(o1, iA1);
                    ((api.java.util.ArrayList) arg1).$init(iA1);
                    arg2 = ((api.java.lang.Iterable) o1).iterator();
                case 30:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 37; continue; }
                case 31:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.parser.ParserStructure.class);
                    o4 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getOperations();
                    o4 = api.f7.q.n0(o4);
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.ParserOperation.class);
                    i5 = (o4 instanceof api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation ? 1 : 0);
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    o5 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o6 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    o4 = bridge.Runtime.cast(o4, api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.class);
                    o4 = ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o4).getConsumers();
                    o4 = api.f7.q.H0(o3, o4);
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o6).$init(o4);
                    o4 = api.f7.q.e(o6);
                    o6 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getOperations();
                    o6 = api.f7.q.d0(o6, i2);
                    o4 = api.f7.q.H0(o4, o6);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getFollowedBy();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o5).$init(o4, o1);
                    block = 36; continue;
                case 33:
                    if (o4 != null) { block = 35; continue; }
                case 34:
                    o5 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o4 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o4).$init(o3);
                    o4 = api.f7.q.e(o4);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getFollowedBy();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o5).$init(o4, o1);
                    block = 36; continue;
                case 35:
                    o5 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o4 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o4).$init(o3);
                    o4 = api.f7.q.e(o4);
                    o6 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getOperations();
                    o4 = api.f7.q.H0(o4, o6);
                    o1 = ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o1).getFollowedBy();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o5).$init(o4, o1);
                case 36:
                    ((api.java.util.Collection) arg1).add(o5);
                    block = 30; continue;
                case 37:
                    arg2 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg2).$init(o0, arg1);
                    arg1 = arg2;
                    block = 39; continue;
                case 38:
                    arg1 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) arg1).$init(o3);
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) arg1).$init(o0, o1);
                case 39:
                    return arg1;
            }
        }
    }

    /** formatError(Ljava/util/List;)Ljava/lang/String; */
    public static Object formatError(Object errors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) errors).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.java.util.List) errors).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.parser.ParseError.class);
                    i2 = ((api.kotlinx.datetime.internal.format.parser.ParseError) o2).getPosition();
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    errors = ((api.java.util.List) errors).get(i1);
                    errors = bridge.Runtime.cast(errors, api.kotlinx.datetime.internal.format.parser.ParseError.class);
                    errors = ((api.kotlinx.datetime.internal.format.parser.ParseError) errors).getMessage();
                    errors = ((api.t7.Functions$a) errors).invoke();
                    errors = bridge.Runtime.cast(errors, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(errors);
                    errors = ((api.java.lang.StringBuilder) o0).$toString();
                    return errors;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i0 = ((api.java.util.List) errors).size();
                    i0 = i0 * 33;
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    o7 = api.kotlinx.datetime.internal.format.parser.ParserKt$formatError$1.INSTANCE;
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    o3 = "Errors: ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = errors;
                    errors = api.f7.q.s0(o0, o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    errors = bridge.Runtime.cast(errors, api.java.lang.StringBuilder.class);
                    errors = ((api.java.lang.StringBuilder) errors).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(errors, o0);
                    return errors;
            }
        }
    }
}
