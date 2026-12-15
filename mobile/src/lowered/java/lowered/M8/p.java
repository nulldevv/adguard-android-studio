package lowered.M8;

/** _Sequences.kt (M8.p) */
public final class p {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.M8.o) self).$init();
        return;
    }

    /** A(LM8/h;Ljava/lang/Iterable;)LM8/h; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.f7.q.Z(arg2);
        i0 = 2;
        o0 = new api.M8.Sequence[i0];
        i1 = 0;
        o1 = null;
        ((Object[]) o0)[i1] = arg1;
        iA0 = 1;
        ((Object[]) o0)[iA0] = arg2;
        arg1 = api.M8.Sequences$n.j(o0);
        arg1 = api.M8.Sequences$n.f(arg1);
        return arg1;
    }

    /** B(LM8/h;Ljava/lang/Object;)LM8/h; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
        arg2 = api.M8.Sequences$n.j(arg2);
        i0 = 2;
        o0 = new api.M8.Sequence[i0];
        i1 = 0;
        o1 = null;
        ((Object[]) o0)[i1] = arg1;
        iA0 = 1;
        ((Object[]) o0)[iA0] = arg2;
        arg1 = api.M8.Sequences$n.j(o0);
        arg1 = api.M8.Sequences$n.f(arg1);
        return arg1;
    }

    /** C(LM8/h;I)LM8/h; */
    public static Object C(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 7; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.M8.k.e();
                    block = 6; continue;
                case 3:
                    i0 = (arg1 instanceof api.M8.c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.M8.c.class);
                    arg1 = ((api.M8.c) arg1).a(arg2);
                    block = 6; continue;
                case 5:
                    o0 = api.M8.Sequences$r.$allocate();
                    ((api.M8.Sequences$r) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Requested element count ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** D(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.Sequences$s.$allocate();
        ((api.M8.Sequences$s) o0).$init(arg1, arg2);
        return o0;
    }

    /** E(LM8/h;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object E(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** F(LM8/h;)Ljava/util/List; */
    public static Object F(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.q.e(o0);
                    return arg1;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.java.util.ArrayList) o1).add(o0);
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.ArrayList) o1).add(o0);
                    block = 5; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** G(LM8/h;)Ljava/util/List; */
    public static Object G(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        arg1 = api.M8.p.E(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** H(LM8/h;)Ljava/util/Set; */
    public static Object H(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.d();
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.V.c(o0);
                    return arg1;
                case 4:
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    ((api.java.util.AbstractCollection) o1).add(o0);
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.AbstractCollection) o1).add(o0);
                    block = 5; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** k(LM8/h;)Ljava/lang/Iterable; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.M8.Iterables$a.$allocate();
        ((api.M8.Iterables$a) o0).$init(arg1);
        return o0;
    }

    /** l(LM8/h;Ljava/lang/Object;)Z */
    public static int l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.M8.p.t(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** m(LM8/h;)I */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    ((api.java.util.Iterator) arg1).next();
                    i0 = i0 + 1;
                    if (i0 >= 0) { block = 1; continue; }
                case 3:
                    api.f7.q.v();
                    block = 1; continue;
                case 4:
                    return i0;
            }
        }
    }

    /** n(LM8/h;I)LM8/h; */
    public static Object n(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 7; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = (arg1 instanceof api.M8.c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.M8.c.class);
                    arg1 = ((api.M8.c) arg1).b(arg2);
                    block = 6; continue;
                case 5:
                    o0 = api.M8.b.$allocate();
                    ((api.M8.b) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Requested element count ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** o(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.e.$allocate();
        i1 = 1;
        ((api.M8.e) o0).$init(arg1, i1, arg2);
        return o0;
    }

    /** p(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M8.e) o0).$init(arg1, i1, arg2);
        return o0;
    }

    /** q(LM8/h;)LM8/h; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.M8.p$b.e;
        arg1 = api.M8.k.p(arg1, o0);
        o0 = "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** r(LM8/h;)Ljava/lang/Object; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    return arg1;
            }
        }
    }

    /** s(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "transform";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.Sequences$f.$allocate();
        o1 = api.M8.p$c.e;
        ((api.M8.Sequences$f) o0).$init(arg1, arg2, o1);
        return o0;
    }

    /** t(LM8/h;Ljava/lang/Object;)I */
    public static int t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** u(LM8/h;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable; */
    public static Object u(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "separator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "postfix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "truncated";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    ((api.java.lang.Appendable) arg2).append(arg4);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    iA3 = 0;
                    arg4 = null;
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    iA3 = iA3 + 1;
                    i1 = 1;
                    if (iA3 <= i1) { block = 4; continue; }
                case 3:
                    ((api.java.lang.Appendable) arg2).append(arg3);
                case 4:
                    if (arg6 < 0) { block = 6; continue; }
                case 5:
                    if (iA3 > arg6) { block = 7; continue; }
                case 6:
                    api.N8.o.b(arg2, o0, arg8);
                    block = 1; continue;
                case 7:
                    if (arg6 < 0) { block = 10; continue; }
                case 8:
                    if (iA3 <= arg6) { block = 10; continue; }
                case 9:
                    ((api.java.lang.Appendable) arg2).append(arg7);
                case 10:
                    ((api.java.lang.Appendable) arg2).append(arg5);
                    return arg2;
            }
        }
    }

    /** v(LM8/h;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object v(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "separator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "postfix";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "truncated";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        arg1 = api.M8.p.u(o1, o2, o3, o4, o5, i6, o7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg2 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** w(LM8/h;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object w(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA4 = null, oA7 = null;
        int i1 = 0, iA2 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ", ";
                case 2:
                    iA8 = arg8 & 2;
                    o0 = "";
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg9 = o0;
                    block = 5; continue;
                case 4:
                    arg9 = arg3;
                case 5:
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = arg4;
                case 8:
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg5 = -1;
                case 10:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg6 = "...";
                case 12:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    iA6 = 0;
                    arg7 = null;
                case 14:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = api.M8.p.v(arg3, arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** x(LM8/h;)Ljava/lang/Object; */
    public static Object x(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.util.Iterator) arg1).next();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    block = 2; continue;
                case 4:
                    return o0;
                case 5:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Sequence is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** y(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "transform";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.Sequences$t.$allocate();
        ((api.M8.Sequences$t) o0).$init(arg1, arg2);
        return o0;
    }

    /** z(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h; */
    public static Object z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "transform";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.M8.Sequences$t.$allocate();
        ((api.M8.Sequences$t) o0).$init(arg1, arg2);
        arg1 = api.M8.k.q(o0);
        return arg1;
    }
}
