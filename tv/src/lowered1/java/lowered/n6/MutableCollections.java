package lowered.n6;

/** MutableCollections.kt (n6.x) */
public final class MutableCollections {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.MutableCollectionsJVM) self).$init();
        return;
    }

    /** C(Ljava/util/Collection;Ljava/lang/Iterable;)Z */
    public static int C(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
                    iA0 = ((api.java.util.Collection) arg1).addAll(arg2);
                    return iA0;
                case 2:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    i1 = ((api.java.util.Collection) arg1).add(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    i0 = 1;
                    block = 3; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** D(Ljava/util/Collection;[Ljava/lang/Object;)Z */
    public static int D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.n6.i.f(arg2);
        iA0 = ((api.java.util.Collection) arg1).addAll(arg2);
        return iA0;
    }

    /** E(Ljava/lang/Iterable;)Ljava/util/Collection; */
    public static Object E(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    block = 3; continue;
                case 2:
                    arg1 = api.n6.q.Z0(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** F(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;Z)Z */
    public static int F(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 != arg3) { block = 1; continue; }
                case 3:
                    ((api.java.util.Iterator) arg1).remove();
                    i0 = 1;
                    block = 1; continue;
                case 4:
                    return i0;
            }
        }
    }

    /** G(Ljava/util/List;Lkotlin/jvm/functions/Function1;Z)Z */
    public static int G(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = api.kotlin.jvm.internal.TypeIntrinsics.b(arg1);
                    iA0 = api.n6.MutableCollections.F(arg1, arg2, arg3);
                    return iA0;
                case 2:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = api.n6.q.o(arg1);
                    i2 = 0;
                    o2 = null;
                    ((api.H6.PrimitiveRanges$h) o0).$init(i2, i1);
                    o0 = ((api.H6.Progressions$f) o0).e();
                    i1 = i2;
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    i3 = ((api.n6.PrimitiveIterators$I) o0).nextInt();
                    o4 = ((api.java.util.List) arg1).get(i3);
                    o5 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    if (i5 != arg3) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg1).set(i1, o4);
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    iA1 = ((api.java.util.List) arg1).size();
                    if (i1 >= iA1) { block = 14; continue; }
                case 10:
                    iA1 = api.n6.q.o(arg1);
                    if (i1 > iA1) { block = 13; continue; }
                case 11:
                    ((api.java.util.List) arg1).remove(iA1);
                    if (iA1 == i1) { block = 13; continue; }
                case 12:
                    iA1 = iA1 + -1;
                    block = 11; continue;
                case 13:
                    iA0 = 1;
                    return iA0;
                case 14:
                    return i2;
            }
        }
    }

    /** H(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 1;
        iA0 = api.n6.MutableCollections.F(arg1, arg2, i0);
        return iA0;
    }

    /** I(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z */
    public static int I(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 1;
        iA0 = api.n6.MutableCollections.G(arg1, arg2, i0);
        return iA0;
    }

    /** J(Ljava/util/List;)Ljava/lang/Object; */
    public static Object J(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).remove(i0);
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** K(Ljava/util/List;)Ljava/lang/Object; */
    public static Object K(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).remove(i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** L(Ljava/util/List;)Ljava/lang/Object; */
    public static Object L(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.n6.q.o(arg1);
                    arg1 = ((api.java.util.List) arg1).remove(i0);
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** M(Ljava/util/List;)Ljava/lang/Object; */
    public static Object M(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    i0 = api.n6.q.o(arg1);
                    arg1 = ((api.java.util.List) arg1).remove(i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** N(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z */
    public static int N(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 0;
        o0 = null;
        iA0 = api.n6.MutableCollections.F(arg1, arg2, i0);
        return iA0;
    }

    /** O(Ljava/util/Collection;Ljava/lang/Iterable;)Z */
    public static int O(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.n6.MutableCollections.E(arg2);
        iA0 = ((api.java.util.Collection) arg1).retainAll(arg2);
        return iA0;
    }
}
