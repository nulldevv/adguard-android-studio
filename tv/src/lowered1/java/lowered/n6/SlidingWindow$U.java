package lowered.n6;

/** SlidingWindow.kt (n6.U) */
public final class SlidingWindow$U {
    /** [Ljava/lang/Object; */
    public Object[] buffer;
    public int capacity;
    public int startIndex;
    public int size;

    /** <init>(I)V */
    public static void initialize(Object self, int capacity) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        oA1 = new api.java.lang.Object[capacity];
        i0 = 0;
        o0 = null;
        ((api.n6.SlidingWindow$U) self).$init(oA1, i0);
        return;
    }

    /** <init>([Ljava/lang/Object;I)V */
    public static void initialize$2(Object self, Object arg1, int filledSize) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.n6.AbstractList) self).$init();
                    ((api.n6.SlidingWindow$U) self).buffer = arg1;
                    if (filledSize < 0) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (filledSize > i0) { block = 3; continue; }
                case 2:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.n6.SlidingWindow$U) self).capacity = iA1;
                    ((api.n6.SlidingWindow$U) self).size = filledSize;
                    return;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "ring buffer filled size: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(filledSize);
                    oA2 = " cannot be larger than the buffer size: ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "ring buffer filled size should not be negative but it is ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(filledSize);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** b(Ln6/U;)[Ljava/lang/Object; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.n6.SlidingWindow$U) arg1).buffer;
        return arg1;
    }

    /** c(Ln6/U;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.n6.SlidingWindow$U) arg1).capacity;
        return iA0;
    }

    /** d(Ln6/U;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.n6.SlidingWindow$U) arg1).startIndex;
        return iA0;
    }

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.n6.SlidingWindow$U) self).size;
        return i0;
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object element) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.SlidingWindow$U) self).h();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.SlidingWindow$U) self).buffer;
                    i1 = ((api.n6.SlidingWindow$U) self).startIndex;
                    i2 = ((api.n6.AbstractCollection) self).size();
                    i1 = i1 + i2;
                    i2 = api.n6.SlidingWindow$U.c(self);
                    i1 = i1 % i2;
                    ((Object[]) o0)[i1] = element;
                    iA1 = ((api.n6.AbstractCollection) self).size();
                    iA1 = iA1 + 1;
                    ((api.n6.SlidingWindow$U) self).size = iA1;
                    return;
                case 2:
                    element = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ring buffer is full";
                    ((api.java.lang.IllegalStateException) element).$init(o0);
                    throw (Throwable) element;
            }
        }
    }

    /** g(I)Ln6/U; */
    public static Object g(Object self, int maxCapacity) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.SlidingWindow$U) self).capacity;
                    i1 = i0 >> 1;
                    i0 = i0 + i1;
                    i0 = i0 + 1;
                    maxCapacity = api.H6.l.e(i0, maxCapacity);
                    i0 = ((api.n6.SlidingWindow$U) self).startIndex;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.SlidingWindow$U) self).buffer;
                    oA1 = api.java.util.Arrays.copyOf$2(o0, maxCapacity);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, o0);
                    block = 3; continue;
                case 2:
                    oA1 = new api.java.lang.Object[maxCapacity];
                    oA1 = ((api.n6.SlidingWindow$U) self).toArray(oA1);
                case 3:
                    o0 = api.n6.SlidingWindow$U.$allocate();
                    i1 = ((api.n6.AbstractCollection) self).size();
                    ((api.n6.SlidingWindow$U) o0).$init(oA1, i1);
                    return o0;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        o0 = api.n6.AbstractList.e;
        i1 = ((api.n6.AbstractCollection) self).size();
        ((api.n6.AbstractList$a) o0).b(index, i1);
        o0 = ((api.n6.SlidingWindow$U) self).buffer;
        i1 = ((api.n6.SlidingWindow$U) self).startIndex;
        i1 = i1 + index;
        index = api.n6.SlidingWindow$U.c(self);
        i1 = i1 % index;
        oA1 = ((Object[]) o0)[i1];
        return oA1;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.AbstractCollection) self).size();
                    i1 = ((api.n6.SlidingWindow$U) self).capacity;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.SlidingWindow$a$U$a.$allocate();
        ((api.n6.SlidingWindow$a$U$a) o0).$init(self);
        return o0;
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.n6.AbstractCollection) self).size();
                    if (arg1 > i0) { block = 8; continue; }
                case 2:
                    if (arg1 <= 0) { block = 7; continue; }
                case 3:
                    i0 = ((api.n6.SlidingWindow$U) self).startIndex;
                    i1 = i0 + arg1;
                    i2 = api.n6.SlidingWindow$U.c(self);
                    i1 = i1 % i2;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o3 = ((api.n6.SlidingWindow$U) self).buffer;
                    i4 = ((api.n6.SlidingWindow$U) self).capacity;
                    api.n6.l.n(o3, o2, i0, i4);
                    o0 = ((api.n6.SlidingWindow$U) self).buffer;
                    i3 = 0;
                    o3 = null;
                    api.n6.l.n(o0, o2, i3, i1);
                    block = 6; continue;
                case 5:
                    o3 = ((api.n6.SlidingWindow$U) self).buffer;
                    api.n6.l.n(o3, o2, i0, i1);
                case 6:
                    ((api.n6.SlidingWindow$U) self).startIndex = i1;
                    i0 = ((api.n6.AbstractCollection) self).size();
                    i0 = i0 - arg1;
                    ((api.n6.SlidingWindow$U) self).size = i0;
                case 7:
                    return;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "n shouldn\'t be greater than the buffer size: n = ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ", size = ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg1 = ((api.n6.AbstractCollection) self).size();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "n shouldn\'t be negative but it is ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.n6.AbstractCollection) self).size();
        o0 = new api.java.lang.Object[i0];
        o0 = ((api.n6.SlidingWindow$U) self).toArray(o0);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray2(Object self, Object array) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "array";
                    api.kotlin.jvm.internal.Intrinsics.f(array, o0);
                    i0 = java.lang.reflect.Array.getLength(array);
                    i1 = ((api.n6.AbstractCollection) self).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.n6.AbstractCollection) self).size();
                    array = api.java.util.Arrays.copyOf$2(array, i0);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(array, o0);
                case 2:
                    i0 = ((api.n6.AbstractCollection) self).size();
                    i1 = ((api.n6.SlidingWindow$U) self).startIndex;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 6; continue; }
                case 4:
                    i4 = ((api.n6.SlidingWindow$U) self).capacity;
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    o4 = ((api.n6.SlidingWindow$U) self).buffer;
                    o4 = ((Object[]) o4)[i1];
                    ((Object[]) array)[i3] = o4;
                    i3 = i3 + 1;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 6:
                    if (i3 >= i0) { block = 8; continue; }
                case 7:
                    o1 = ((api.n6.SlidingWindow$U) self).buffer;
                    o1 = ((Object[]) o1)[i2];
                    ((Object[]) array)[i3] = o1;
                    i3 = i3 + 1;
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    array = api.n6.q.g(i0, array);
                    return array;
            }
        }
    }
}
