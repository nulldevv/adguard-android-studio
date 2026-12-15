package lowered.n6;

/** Collections.kt (n6.s) */
public final class Collections$s {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.CollectionsJVM) self).$init();
        return;
    }

    /** h([Ljava/lang/Object;)Ljava/util/ArrayList; */
    public static Object h(Object elements) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    i0 = java.lang.reflect.Array.getLength(elements);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    elements = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) elements).$init();
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = api.n6.Collections$g.$allocate();
                    i2 = 1;
                    ((api.n6.Collections$g) o1).$init(elements, i2);
                    ((api.java.util.ArrayList) o0).$init(o1);
                    elements = o0;
                case 3:
                    return elements;
            }
        }
    }

    /** i([Ljava/lang/Object;)Ljava/util/Collection; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.Collections$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n6.Collections$g) o0).$init(arg1, i1);
        return o0;
    }

    /** j(Ljava/util/List;IILkotlin/jvm/functions/Function1;)I */
    public static int j(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "comparison";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    api.n6.Collections$s.u(i0, arg2, arg3);
                    arg3 = arg3 + -1;
                case 1:
                    if (arg2 > arg3) { block = 7; continue; }
                case 2:
                    i0 = arg2 + arg3;
                    i0 = i0 >>> 1;
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    arg2 = i0 + 1;
                    block = 1; continue;
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg3 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return i0;
                case 7:
                    arg2 = arg2 + 1;
                    iA0 = -arg2;
                    return iA0;
            }
        }
    }

    /** k(Ljava/util/List;Ljava/lang/Comparable;II)I */
    public static int k(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    api.n6.Collections$s.u(i0, arg3, arg4);
                    arg4 = arg4 + -1;
                case 1:
                    if (arg3 > arg4) { block = 7; continue; }
                case 2:
                    i0 = arg3 + arg4;
                    i0 = i0 >>> 1;
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Comparable.class);
                    i1 = api.q6.a.d(o1, arg2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    arg3 = i0 + 1;
                    block = 1; continue;
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg4 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return i0;
                case 7:
                    arg3 = arg3 + 1;
                    iA0 = -arg3;
                    return iA0;
            }
        }
    }

    /** l(Ljava/util/List;Ljava/lang/Comparable;IIILjava/lang/Object;)I */
    public static int l(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = ((api.java.util.List) arg1).size();
                case 4:
                    iA0 = api.n6.Collections$s.k(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** m()Ljava/util/List; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.n6.Collections$C.e;
        return o0;
    }

    /** n(Ljava/util/Collection;)LH6/h; */
    public static Object getIndices(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.H6.PrimitiveRanges$h.$allocate();
        iA0 = ((api.java.util.Collection) arg1).size();
        iA0 = iA0 + -1;
        i1 = 0;
        o1 = null;
        ((api.H6.PrimitiveRanges$h) o0).$init(i1, iA0);
        return o0;
    }

    /** o(Ljava/util/List;)I */
    public static int getLastIndex(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = ((api.java.util.List) arg1).size();
        iA0 = iA0 + -1;
        return iA0;
    }

    /** p([Ljava/lang/Object;)Ljava/util/List; */
    public static Object p(Object elements) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    i0 = java.lang.reflect.Array.getLength(elements);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    elements = api.n6.i.f(elements);
                    block = 3; continue;
                case 2:
                    elements = api.n6.q.m();
                case 3:
                    return elements;
            }
        }
    }

    /** q(Ljava/lang/Object;)Ljava/util/List; */
    public static Object q(Object element) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (element == null) { block = 2; continue; }
                case 1:
                    element = api.n6.q.e(element);
                    block = 3; continue;
                case 2:
                    element = api.n6.q.m();
                case 3:
                    return element;
            }
        }
    }

    /** r([Ljava/lang/Object;)Ljava/util/List; */
    public static Object r(Object elements) throws Throwable {
        Object o0 = null;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
        elements = api.n6.i.G(elements);
        return elements;
    }

    /** s([Ljava/lang/Object;)Ljava/util/List; */
    public static Object s(Object elements) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    i0 = java.lang.reflect.Array.getLength(elements);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    elements = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) elements).$init();
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = api.n6.Collections$g.$allocate();
                    i2 = 1;
                    ((api.n6.Collections$g) o1).$init(elements, i2);
                    ((api.java.util.ArrayList) o0).$init(o1);
                    elements = o0;
                case 3:
                    return elements;
            }
        }
    }

    /** t(Ljava/util/List;)Ljava/util/List; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = api.n6.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.n6.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** u(III)V */
    public static void u(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ").";
                    o1 = "fromIndex (";
                    if (arg2 > arg3) { block = 6; continue; }
                case 1:
                    if (arg2 < 0) { block = 5; continue; }
                case 2:
                    if (arg3 > arg1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "toIndex (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    oA2 = ") is greater than size (";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 5:
                    oA0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    oA1 = ") is less than zero.";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 6:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA1 = ") is greater than toIndex (";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** v()V */
    public static void v() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.ArithmeticException.$allocate();
        o1 = "Count overflow has happened.";
        ((api.java.lang.ArithmeticException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** w()V */
    public static void w() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.ArithmeticException.$allocate();
        o1 = "Index overflow has happened.";
        ((api.java.lang.ArithmeticException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
