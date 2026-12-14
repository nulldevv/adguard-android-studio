package lowered.androidx.collection;

/** androidx.collection.CircularArray */
public final class CircularArray {
    public int mCapacityBitmask;
    /** [Ljava/lang/Object; */
    public Object[] mElements;
    public int mHead;
    public int mTail;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.androidx.collection.CircularArray) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    if (arg1 < i0) { block = 6; continue; }
                case 1:
                    i1 = 0x40000000;
                    if (arg1 > i1) { block = 5; continue; }
                case 2:
                    i1 = api.java.lang.Integer.bitCount(arg1);
                    if (i1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = arg1 + -1;
                    arg1 = api.java.lang.Integer.highestOneBit(arg1);
                    arg1 = arg1 << i0;
                case 4:
                    i0 = arg1 + -1;
                    ((api.androidx.collection.CircularArray) self).mCapacityBitmask = i0;
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.androidx.collection.CircularArray) self).mElements = oA1;
                    return;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "capacity must be <= 2^30";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "capacity must be >= 1";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** doubleCapacity()V */
    public static void doubleCapacity(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.androidx.collection.CircularArray) self).mHead;
                    i3 = i1 - i2;
                    i4 = i1 << 1;
                    if (i4 < 0) { block = 2; continue; }
                case 1:
                    o5 = new api.java.lang.Object[i4];
                    i6 = 0;
                    o6 = null;
                    api.java.lang.System.arraycopy(o0, i2, o5, i6, i3);
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i2 = ((api.androidx.collection.CircularArray) self).mHead;
                    api.java.lang.System.arraycopy(o0, i6, o5, i3, i2);
                    ((api.androidx.collection.CircularArray) self).mElements = o5;
                    ((api.androidx.collection.CircularArray) self).mHead = i6;
                    ((api.androidx.collection.CircularArray) self).mTail = i1;
                    i4 = i4 + -1;
                    ((api.androidx.collection.CircularArray) self).mCapacityBitmask = i4;
                    return;
                case 2:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Max array capacity exceeded";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addFirst(Ljava/lang/Object;)V */
    public static void addFirst(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i0 = i0 + -1;
                    i1 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    i0 = i0 & i1;
                    ((api.androidx.collection.CircularArray) self).mHead = i0;
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    ((Object[]) o1)[i0] = arg1;
                    iA1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (i0 != iA1) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.CircularArray) self).doubleCapacity();
                case 2:
                    return;
            }
        }
    }

    /** addLast(Ljava/lang/Object;)V */
    public static void addLast(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    ((Object[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    iA1 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    iA1 = iA1 & i1;
                    ((api.androidx.collection.CircularArray) self).mTail = iA1;
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.CircularArray) self).doubleCapacity();
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.collection.CircularArray) self).size();
        ((api.androidx.collection.CircularArray) self).removeFromStart(i0);
        return;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.collection.CircularArray) self).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i1 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = i1 + arg1;
                    arg1 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    arg1 = arg1 & i1;
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 3:
                    oA1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getFirst()Ljava/lang/Object; */
    public static Object getFirst(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    o0 = ((Object[]) o1)[i0];
                    return o0;
                case 2:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** getLast()Ljava/lang/Object; */
    public static Object getLast(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i1 = i1 + -1;
                    i2 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    i1 = i1 & i2;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 2:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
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

    /** popFirst()Ljava/lang/Object; */
    public static Object popFirst(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    o2 = ((Object[]) o1)[i0];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o1)[i0] = o3;
                    i0 = i0 + 1;
                    i1 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    i0 = i0 & i1;
                    ((api.androidx.collection.CircularArray) self).mHead = i0;
                    return o2;
                case 2:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** popLast()Ljava/lang/Object; */
    public static Object popLast(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.CircularArray) self).mHead;
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i1 = i1 + -1;
                    i0 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    i0 = i0 & i1;
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    o2 = ((Object[]) o1)[i0];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o1)[i0] = o3;
                    ((api.androidx.collection.CircularArray) self).mTail = i0;
                    return o2;
                case 2:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** removeFromEnd(I)V */
    public static void removeFromEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.collection.CircularArray) self).size();
                    if (arg1 > i0) { block = 15; continue; }
                case 3:
                    i0 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (arg1 >= i0) { block = 5; continue; }
                case 4:
                    i0 = i0 - arg1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i1 = i0;
                case 7:
                    i2 = ((api.androidx.collection.CircularArray) self).mTail;
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.collection.CircularArray) self).mElements;
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    i0 = i2 - i0;
                    arg1 = arg1 - i0;
                    i2 = i2 - i0;
                    ((api.androidx.collection.CircularArray) self).mTail = i2;
                    if (arg1 <= 0) { block = 14; continue; }
                case 10:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    ((api.androidx.collection.CircularArray) self).mTail = i0;
                    i0 = i0 - arg1;
                    arg1 = i0;
                case 11:
                    i1 = ((api.androidx.collection.CircularArray) self).mTail;
                    if (arg1 >= i1) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    ((Object[]) o1)[arg1] = o3;
                    arg1 = arg1 + 1;
                    block = 11; continue;
                case 13:
                    ((api.androidx.collection.CircularArray) self).mTail = i0;
                case 14:
                    return;
                case 15:
                    oA1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** removeFromStart(I)V */
    public static void removeFromStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.collection.CircularArray) self).size();
                    if (arg1 > i0) { block = 13; continue; }
                case 3:
                    o0 = ((api.androidx.collection.CircularArray) self).mElements;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.androidx.collection.CircularArray) self).mHead;
                    i2 = i0 - i1;
                    if (arg1 >= i2) { block = 5; continue; }
                case 4:
                    i0 = i1 + arg1;
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    o3 = ((api.androidx.collection.CircularArray) self).mElements;
                    ((Object[]) o3)[i1] = o2;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    i1 = ((api.androidx.collection.CircularArray) self).mHead;
                    i0 = i0 - i1;
                    arg1 = arg1 - i0;
                    i1 = i1 + i0;
                    i0 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
                    i0 = i0 & i1;
                    ((api.androidx.collection.CircularArray) self).mHead = i0;
                    if (arg1 <= 0) { block = 12; continue; }
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (i0 >= arg1) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.collection.CircularArray) self).mElements;
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    ((api.androidx.collection.CircularArray) self).mHead = arg1;
                case 12:
                    return;
                case 13:
                    oA1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.collection.CircularArray) self).mTail;
        i1 = ((api.androidx.collection.CircularArray) self).mHead;
        i0 = i0 - i1;
        i1 = ((api.androidx.collection.CircularArray) self).mCapacityBitmask;
        i0 = i0 & i1;
        return i0;
    }
}
