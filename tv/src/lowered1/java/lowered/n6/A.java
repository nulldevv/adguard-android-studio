package lowered.n6;

/** _Collections.kt (n6.A) */
public final class A {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.z) self).$init();
        return;
    }

    /** A0(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object A0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** B0(Ljava/lang/Iterable;)Ljava/lang/Comparable; */
    public static Object B0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Comparable.class);
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Comparable.class);
                    i2 = ((api.java.lang.Comparable) o0).compareTo(o1);
                    if (i2 >= 0) { block = 3; continue; }
                case 5:
                    o0 = o1;
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** C0(Ljava/lang/Iterable;)Ljava/lang/Comparable; */
    public static Object C0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Comparable.class);
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Comparable.class);
                    i2 = ((api.java.lang.Comparable) o0).compareTo(o1);
                    if (i2 <= 0) { block = 3; continue; }
                case 5:
                    o0 = o1;
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object D0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = api.n6.MutableCollections.E(arg2);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = ((api.java.util.Collection) arg2).contains(o1);
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List; */
    public static Object E0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    i4 = 1;
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o3, arg2);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i2 = i4;
                    i4 = i1;
                case 5:
                    if (i4 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object F0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    arg1 = api.n6.q.H0(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    api.n6.q.C(o0, arg1);
                    api.n6.q.C(o0, arg2);
                    return o0;
            }
        }
    }

    /** G0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List; */
    public static Object G0(Object arg1, Object arg2) throws Throwable {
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
                    arg1 = api.n6.q.I0(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    api.n6.q.C(o0, arg1);
                    ((api.java.util.ArrayList) o0).add(arg2);
                    return o0;
            }
        }
    }

    /** H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object H0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
                    i2 = ((api.java.util.Collection) arg2).size();
                    i1 = i1 + i2;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.java.util.ArrayList) o0).addAll(arg1);
                    ((api.java.util.ArrayList) o0).addAll(arg2);
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    api.n6.q.C(o0, arg2);
                    return o0;
            }
        }
    }

    /** I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List; */
    public static Object I0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        i1 = ((api.java.util.Collection) arg1).size();
        i1 = i1 + 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.java.util.ArrayList) o0).addAll(arg1);
        ((api.java.util.ArrayList) o0).add(arg2);
        return o0;
    }

    /** J0(Ljava/util/Collection;LF6/c;)Ljava/lang/Object; */
    public static Object J0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "random";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).size();
                    iA1 = ((api.F6.Random$c) arg2).d(i0);
                    arg1 = api.n6.q.f0(arg1, iA1);
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    arg2 = "Collection is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** K0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object K0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).size();
                    i1 = 1;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 3:
                    arg1 = api.n6.A.a1(arg1);
                    api.n6.z.X(arg1);
                    return arg1;
            }
        }
    }

    /** L0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object L0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = api.n6.q.M0(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    iA0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Collection has more than one element.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Collection is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** M0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object M0(Object arg1) throws Throwable {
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
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "List has more than one element.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** N0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object N0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg1).size();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.java.util.List) arg1).get(i0);
                case 3:
                    return o1;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    iA0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    return o0;
            }
        }
    }

    /** O0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object O0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** P0(Ljava/util/List;LH6/h;)Ljava/util/List; */
    public static Object P0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "indices";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.H6.PrimitiveRanges$h) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.H6.PrimitiveRanges$h) arg2).getStart();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    arg2 = ((api.H6.PrimitiveRanges$h) arg2).getEndInclusive();
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    iA1 = iA1 + 1;
                    arg1 = ((api.java.util.List) arg1).subList(i0, iA1);
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
            }
        }
    }

    /** Q0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object Q0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    i2 = 1;
                    if (i1 > i2) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = new api.java.lang.Comparable[iA0];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Comparable[].class);
                    api.n6.l.v(o0);
                    arg1 = api.n6.i.f(arg1);
                    return arg1;
                case 4:
                    arg1 = api.n6.A.a1(arg1);
                    api.n6.q.A(arg1);
                    return arg1;
            }
        }
    }

    /** R0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object R0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.q6.a.f();
        arg1 = api.n6.q.S0(arg1, o0);
        return arg1;
    }

    /** S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List; */
    public static Object S0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "comparator";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    i2 = 1;
                    if (i1 > i2) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = new api.java.lang.Object[iA0];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    api.n6.l.w(arg1, arg2);
                    arg1 = api.n6.i.f(arg1);
                    return arg1;
                case 4:
                    arg1 = api.n6.A.a1(arg1);
                    api.n6.q.B(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** T0(Ljava/lang/Iterable;)I */
    public static int T0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i0 = i0 + i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** U0(Ljava/lang/Iterable;I)Ljava/util/List; */
    public static Object U0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 12; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 3:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).size();
                    if (arg2 < i0) { block = 6; continue; }
                case 5:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 6:
                    if (arg2 != i1) { block = 8; continue; }
                case 7:
                    arg1 = api.n6.q.l0(arg1);
                    arg1 = api.n6.q.e(arg1);
                    return arg1;
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 9:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + i1;
                    if (i2 != arg2) { block = 9; continue; }
                case 11:
                    arg1 = api.n6.Collections$s.t(o0);
                    return arg1;
                case 12:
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

    /** V0(Ljava/util/List;I)Ljava/util/List; */
    public static Object V0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 15; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 3:
                    i0 = ((api.java.util.List) arg1).size();
                    if (arg2 < i0) { block = 5; continue; }
                case 4:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 5:
                    i1 = 1;
                    if (arg2 != i1) { block = 7; continue; }
                case 6:
                    arg1 = api.n6.q.x0(arg1);
                    arg1 = api.n6.q.e(arg1);
                    return arg1;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(arg2);
                    i2 = (arg1 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    arg2 = i0 - arg2;
                case 9:
                    if (arg2 >= i0) { block = 14; continue; }
                case 10:
                    o2 = ((api.java.util.List) arg1).get(arg2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    arg2 = arg2 + 1;
                    block = 9; continue;
                case 11:
                    i0 = i0 - arg2;
                    arg1 = ((api.java.util.List) arg1).listIterator(i0);
                case 12:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 14; continue; }
                case 13:
                    oA1 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.ArrayList) o1).add(oA1);
                    block = 12; continue;
                case 14:
                    return o1;
                case 15:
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

    /** W0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object W0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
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

    /** X0(Ljava/lang/Iterable;)Ljava/util/HashSet; */
    public static Object X0(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.util.HashSet.$allocate();
        i1 = 12;
        i1 = api.n6.q.x(arg1, i1);
        i1 = api.n6.L.d(i1);
        ((api.java.util.HashSet) o0).$init(i1);
        arg1 = api.n6.A.W0(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.HashSet.class);
        return arg1;
    }

    /** Y(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z */
    public static int Y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "predicate";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 7:
                    return i1;
            }
        }
    }

    /** Y0(Ljava/util/Collection;)[I */
    public static Object Y0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.util.Collection) arg1).size();
                    o0 = new int[i0];
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    i3 = i1 + 1;
                    ((int[]) o0)[i1] = i2;
                    i1 = i3;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** Z(Ljava/lang/Iterable;)LU7/h; */
    public static Object Z(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.Sequences$a.$allocate();
        ((api.n6.Sequences$a) o0).$init(arg1);
        return o0;
    }

    /** Z0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object Z0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    arg1 = api.n6.q.b1(o0);
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                case 7:
                    arg1 = api.n6.q.e(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = api.n6.q.m();
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.n6.A.a1(arg1);
                    arg1 = api.n6.Collections$s.t(arg1);
                    return arg1;
            }
        }
    }

    /** a0(Ljava/lang/Iterable;I)Ljava/util/List; */
    public static Object a0(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 1;
        arg1 = api.n6.A.f1(arg1, arg2, arg2, i0);
        return arg1;
    }

    /** a1(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object a1(Object arg1) throws Throwable {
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
                    arg1 = api.n6.q.b1(arg1);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = api.n6.A.W0(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
            }
        }
    }

    /** b0(Ljava/lang/Iterable;Ljava/lang/Object;)Z */
    public static int b0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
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
                    iA0 = ((api.java.util.Collection) arg1).contains(arg2);
                    return iA0;
                case 2:
                    iA0 = api.n6.q.q0(arg1, arg2);
                    if (iA0 < 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** b1(Ljava/util/Collection;)Ljava/util/List; */
    public static Object b1(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        return o0;
    }

    /** c0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object c0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.n6.q.c1(arg1);
        arg1 = api.n6.q.Z0(arg1);
        return arg1;
    }

    /** c1(Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object c1(Object arg1) throws Throwable {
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
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    ((api.java.util.LinkedHashSet) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = api.n6.A.W0(arg1, o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                case 3:
                    return o0;
            }
        }
    }

    /** d0(Ljava/lang/Iterable;I)Ljava/util/List; */
    public static Object d0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 24; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.n6.q.Z0(arg1);
                    return arg1;
                case 3:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    i1 = i1 - arg2;
                    if (i1 > 0) { block = 6; continue; }
                case 5:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 6:
                    i2 = 1;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    arg1 = api.n6.q.w0(arg1);
                    arg1 = api.n6.q.e(arg1);
                    return arg1;
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    i1 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 9:
                    i1 = (arg1 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    i0 = ((api.java.util.Collection) o0).size();
                case 11:
                    if (arg2 >= i0) { block = 16; continue; }
                case 12:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o1 = ((api.java.util.List) o1).get(arg2);
                    ((api.java.util.ArrayList) o2).add(o1);
                    arg2 = arg2 + 1;
                    block = 11; continue;
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).listIterator(arg2);
                case 14:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    oA1 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.util.ArrayList) o2).add(oA1);
                    block = 14; continue;
                case 16:
                    return o2;
                case 17:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                case 18:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 19:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    if (i0 < arg2) { block = 22; continue; }
                case 21:
                    ((api.java.util.ArrayList) o2).add(o1);
                    block = 19; continue;
                case 22:
                    i0 = i0 + 1;
                    block = 19; continue;
                case 23:
                    arg1 = api.n6.Collections$s.t(o2);
                    return arg1;
                case 24:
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

    /** d1(Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object d1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    i0 = ((api.java.util.Collection) o0).size();
                    i0 = api.n6.L.d(i0);
                    ((api.java.util.LinkedHashSet) o1).$init(i0);
                    arg1 = api.n6.A.W0(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                case 7:
                    arg1 = api.n6.V.c(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = api.n6.V.d();
                case 9:
                    return arg1;
                case 10:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = api.n6.A.W0(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    arg1 = api.n6.Sets$X.h(arg1);
                    return arg1;
            }
        }
    }

    /** e0(Ljava/util/List;I)Ljava/util/List; */
    public static Object e0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 - arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg2 = api.H6.l.c(i0, arg2);
                    arg1 = api.n6.q.U0(arg1, arg2);
                    return arg1;
                case 2:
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

    /** e1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object e1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = api.n6.q.c1(arg1);
        api.n6.q.C(arg1, arg2);
        return arg1;
    }

    /** f0(Ljava/lang/Iterable;I)Ljava/lang/Object; */
    public static Object f0(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.java.util.List) arg1).get(arg2);
                    return arg1;
                case 2:
                    o0 = api.n6.A$b.$allocate();
                    ((api.n6.A$b) o0).$init(arg2);
                    arg1 = api.n6.A.g0(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** f1(Ljava/lang/Iterable;IIZ)Ljava/util/List; */
    public static Object f1(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    api.n6.SlidingWindow$Z.a(arg2, arg3);
                    i0 = (arg1 instanceof api.java.util.RandomAccess ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg1).size();
                    i2 = i0 / arg3;
                    i3 = i0 % arg3;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i3 = i1;
                    block = 5; continue;
                case 4:
                    i3 = 1;
                case 5:
                    i2 = i2 + i3;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init(i2);
                    i2 = i1;
                case 6:
                    if (i2 < 0) { block = 14; continue; }
                case 7:
                    if (i2 >= i0) { block = 14; continue; }
                case 8:
                    i4 = i0 - i2;
                    i4 = api.H6.l.e(arg2, i4);
                    if (i4 >= arg2) { block = 10; continue; }
                case 9:
                    if (arg4 == 0) { block = 14; continue; }
                case 10:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init(i4);
                    i6 = i1;
                case 11:
                    if (i6 >= i4) { block = 13; continue; }
                case 12:
                    i7 = i6 + i2;
                    o7 = ((api.java.util.List) arg1).get(i7);
                    ((api.java.util.ArrayList) o5).add(o7);
                    i6 = i6 + 1;
                    block = 11; continue;
                case 13:
                    ((api.java.util.ArrayList) o3).add(o5);
                    i2 = i2 + arg3;
                    block = 6; continue;
                case 14:
                    return o3;
                case 15:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    arg1 = api.n6.SlidingWindow$Z.b(arg1, arg2, arg3, arg4, i1);
                case 16:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    oA1 = ((api.java.util.Iterator) arg1).next();
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.List.class);
                    ((api.java.util.ArrayList) o0).add(oA1);
                    block = 16; continue;
                case 18:
                    return o0;
            }
        }
    }

    /** g0(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object g0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "defaultValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg2 < 0) { block = 4; continue; }
                case 2:
                    i0 = api.n6.q.o(arg1);
                    if (arg2 > i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.List) arg1).get(arg2);
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                case 5:
                    return arg1;
                case 6:
                    if (arg2 >= 0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 9:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = i0 + 1;
                    if (arg2 != i0) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    i0 = i2;
                    block = 9; continue;
                case 13:
                    arg1 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    return arg1;
            }
        }
    }

    /** g1(Ljava/lang/Iterable;)Ljava/lang/Iterable; */
    public static Object g1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.Iterables$G.$allocate();
        o1 = api.n6.A$c.$allocate();
        ((api.n6.A$c) o1).$init(arg1);
        ((api.n6.Iterables$G) o0).$init(o1);
        return o0;
    }

    /** h0(Ljava/lang/Iterable;I)Ljava/lang/Object; */
    public static Object h0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = api.n6.q.p0(arg1, arg2);
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg2 >= 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i3 = i1 + 1;
                    if (arg2 != i1) { block = 8; continue; }
                case 7:
                    return o2;
                case 8:
                    i1 = i3;
                    block = 5; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** h1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object h1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                    o1 = ((api.java.lang.Iterable) arg2).iterator();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    iA0 = api.n6.q.x(arg1, i3);
                    iA1 = api.n6.q.x(arg2, i3);
                    iA0 = api.java.lang.Math.min(iA0, iA1);
                    ((api.java.util.ArrayList) o2).$init(iA0);
                case 1:
                    iA0 = ((api.java.util.Iterator) o0).hasNext();
                    if (iA0 == 0) { block = 4; continue; }
                case 2:
                    iA0 = ((api.java.util.Iterator) o1).hasNext();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.Iterator) o0).next();
                    arg2 = ((api.java.util.Iterator) o1).next();
                    arg1 = api.m6.Tuples$t.a(arg1, arg2);
                    ((api.java.util.ArrayList) o2).add(arg1);
                    block = 1; continue;
                case 4:
                    return o2;
            }
        }
    }

    /** i0(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object i0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "predicate";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** j0(Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object j0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        arg1 = api.n6.A.k0(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** k0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object k0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 4:
                    return arg2;
            }
        }
    }

    /** l0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object l0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = api.n6.q.m0(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    return arg1;
                case 4:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Collection is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object m0(Object arg1) throws Throwable {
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
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object n0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    return arg1;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    return arg1;
            }
        }
    }

    /** o0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object o0(Object arg1) throws Throwable {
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
                    arg1 = ((api.java.util.List) arg1).get(i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** p0(Ljava/util/List;I)Ljava/lang/Object; */
    public static Object p0(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = api.n6.q.o(arg1);
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.List) arg1).get(arg2);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** q0(Ljava/lang/Iterable;Ljava/lang/Object;)I */
    public static int q0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).indexOf(arg2);
                    return iA0;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    api.n6.q.w();
                case 6:
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 9:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** r0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object r0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = api.n6.q.c1(arg1);
        api.n6.MutableCollections.O(arg1, arg2);
        return arg1;
    }

    /** s0(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable; */
    public static Object s0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "separator";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "postfix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = "truncated";
                    api.kotlin.jvm.internal.Intrinsics.f(arg7, o0);
                    ((api.java.lang.Appendable) arg2).append(arg4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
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
                    api.V7.o.b(arg2, o0, arg8);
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

    /** t0(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable; */
    public static Object t0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA5 = null, oA8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ", ";
                    block = 3; continue;
                case 2:
                    o0 = arg3;
                case 3:
                    i1 = arg9 & 4;
                    o2 = "";
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o1 = arg4;
                case 6:
                    i3 = arg9 & 8;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = arg5;
                case 9:
                    i3 = arg9 & 16;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = -1;
                    block = 12; continue;
                case 11:
                    i3 = arg6;
                case 12:
                    i4 = arg9 & 32;
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = "...";
                    block = 15; continue;
                case 14:
                    o4 = arg7;
                case 15:
                    i5 = arg9 & 64;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i5 = 0;
                    o5 = null;
                    block = 18; continue;
                case 17:
                    o5 = arg8;
                case 18:
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = o0;
                    oA5 = o1;
                    arg7 = o2;
                    iA7 = i3;
                    oA8 = o4;
                    arg10 = o5;
                    o0 = api.n6.A.s0(arg3, arg4, arg5, oA5, arg7, iA7, oA8, arg10);
                    return o0;
            }
        }
    }

    /** u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object u0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "separator";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "postfix";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "truncated";
        api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        arg1 = api.n6.A.s0(o1, o2, o3, o4, o5, i6, o7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg2 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        return arg1;
    }

    /** v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object v0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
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
                    arg1 = api.n6.A.u0(arg3, arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** w0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object w0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = api.n6.q.x0(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    block = 4; continue;
                case 6:
                    return o0;
                case 7:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Collection is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** x0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object x0(Object arg1) throws Throwable {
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
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "List is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** y0(Ljava/lang/Iterable;)Ljava/lang/Object; */
    public static Object y0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                    o1 = ((api.java.util.List) arg1).get(i0);
                case 4:
                    return o1;
                case 5:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o0 = ((api.java.util.Iterator) arg1).next();
                case 8:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    block = 8; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** z0(Ljava/util/List;)Ljava/lang/Object; */
    public static Object z0(Object arg1) throws Throwable {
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
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                case 3:
                    return arg1;
            }
        }
    }
}
