package lowered.androidx.collection;

/** ArraySet.java (androidx.collection.ArraySet) */
public final class ArraySet {
    public static final int BASE_SIZE = 4;
    public static final int CACHE_SIZE = 10;
    public static final boolean DEBUG = false;
    /** [I */
    public static int[] INT;
    /** [Ljava/lang/Object; */
    public static Object[] OBJECT;
    public static final String TAG = "ArraySet";
    /** [Ljava/lang/Object; */
    public static Object[] sBaseCache;
    public static int sBaseCacheSize;
    /** [Ljava/lang/Object; */
    public static Object[] sTwiceBaseCache;
    public static int sTwiceBaseCacheSize;
    /** [Ljava/lang/Object; */
    public Object[] mArray;
    /** Landroidx/collection/MapCollections; */
    public Object mCollections;
    /** [I */
    public int[] mHashes;
    public int mSize;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new int[i0];
        api.androidx.collection.ArraySet.INT = o1;
        o0 = new api.java.lang.Object[i0];
        api.androidx.collection.ArraySet.OBJECT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.collection.ArraySet) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.collection.ArraySet.INT;
                    ((api.androidx.collection.ArraySet) self).mHashes = oA1;
                    oA1 = api.androidx.collection.ArraySet.OBJECT;
                    ((api.androidx.collection.ArraySet) self).mArray = oA1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.collection.ArraySet) self).allocArrays(arg1);
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.collection.ArraySet) self).mSize = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/collection/ArraySet;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.collection.ArraySet) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.ArraySet) self).addAll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.collection.ArraySet) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.ArraySet) self).addAll$2(arg1);
                case 2:
                    return;
            }
        }
    }

    /** allocArrays(I)V */
    public static void allocArrays(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (arg1 != i0) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.collection.ArraySet.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o4 = api.androidx.collection.ArraySet.sTwiceBaseCache;
                        if (o4 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.collection.ArraySet) self).mArray = o4;
                        oA1 = ((Object[]) o4)[i2];
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Object[].class);
                        api.androidx.collection.ArraySet.sTwiceBaseCache = oA1;
                        oA1 = ((Object[]) o4)[i3];
                        oA1 = bridge.Runtime.cast(oA1, int[].class);
                        ((api.androidx.collection.ArraySet) self).mHashes = oA1;
                        ((Object[]) o4)[i3] = o1;
                        ((Object[]) o4)[i2] = o1;
                        arg1 = api.androidx.collection.ArraySet.sTwiceBaseCacheSize;
                        arg1 = arg1 - i3;
                        api.androidx.collection.ArraySet.sTwiceBaseCacheSize = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) oA1;
                case 8:
                    i0 = 4;
                    if (arg1 != i0) { block = 16; continue; }
                case 9:
                    o0 = api.androidx.collection.ArraySet.class;
                    bridge.Runtime.lock(o0);
                case 10:
                    try {
                        o4 = api.androidx.collection.ArraySet.sBaseCache;
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        ((api.androidx.collection.ArraySet) self).mArray = o4;
                        oA1 = ((Object[]) o4)[i2];
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Object[].class);
                        api.androidx.collection.ArraySet.sBaseCache = oA1;
                        oA1 = ((Object[]) o4)[i3];
                        oA1 = bridge.Runtime.cast(oA1, int[].class);
                        ((api.androidx.collection.ArraySet) self).mHashes = oA1;
                        ((Object[]) o4)[i3] = o1;
                        ((Object[]) o4)[i2] = o1;
                        arg1 = api.androidx.collection.ArraySet.sBaseCacheSize;
                        arg1 = arg1 - i3;
                        api.androidx.collection.ArraySet.sBaseCacheSize = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    throw (Throwable) oA1;
                case 16:
                    o0 = new int[arg1];
                    ((api.androidx.collection.ArraySet) self).mHashes = o0;
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.androidx.collection.ArraySet) self).mArray = oA1;
                    return;
            }
        }
    }

    /** freeArrays([I[Ljava/lang/Object;I)V */
    public static void freeArrays(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i5 = 10;
                    i6 = 1;
                    if (i0 != i1) { block = 11; continue; }
                case 1:
                    o0 = api.androidx.collection.ArraySet.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        i1 = api.androidx.collection.ArraySet.sTwiceBaseCacheSize;
                        if (i1 >= i5) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.collection.ArraySet.sTwiceBaseCache;
                        ((Object[]) arg2)[i4] = o1;
                        ((Object[]) arg2)[i6] = arg1;
                        arg3 = arg3 - i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (arg3 < i3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((Object[]) arg2)[arg3] = o2;
                        arg3 = arg3 + -1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        api.androidx.collection.ArraySet.sTwiceBaseCache = arg2;
                        iA0 = api.androidx.collection.ArraySet.sTwiceBaseCacheSize;
                        iA0 = iA0 + i6;
                        api.androidx.collection.ArraySet.sTwiceBaseCacheSize = iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 4;
                    if (i0 != i1) { block = 22; continue; }
                case 12:
                    o0 = api.androidx.collection.ArraySet.class;
                    bridge.Runtime.lock(o0);
                case 13:
                    try {
                        i1 = api.androidx.collection.ArraySet.sBaseCacheSize;
                        if (i1 >= i5) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        o1 = api.androidx.collection.ArraySet.sBaseCache;
                        ((Object[]) arg2)[i4] = o1;
                        ((Object[]) arg2)[i6] = arg1;
                        arg3 = arg3 - i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    try {
                        if (arg3 < i3) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    try {
                        ((Object[]) arg2)[arg3] = o2;
                        arg3 = arg3 + -1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 18:
                    try {
                        api.androidx.collection.ArraySet.sBaseCache = arg2;
                        iA0 = api.androidx.collection.ArraySet.sBaseCacheSize;
                        iA0 = iA0 + i6;
                        api.androidx.collection.ArraySet.sBaseCacheSize = iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 19:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 20:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 21:
                    throw (Throwable) arg1;
                case 22:
                    return;
            }
        }
    }

    /** getCollection()Landroidx/collection/MapCollections; */
    public static Object getCollection(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.ArraySet) self).mCollections;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.ArraySet$1.$allocate();
                    ((api.androidx.collection.ArraySet$1) o0).$init(self);
                    ((api.androidx.collection.ArraySet) self).mCollections = o0;
                case 2:
                    o0 = ((api.androidx.collection.ArraySet) self).mCollections;
                    return o0;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;I)I */
    public static int indexOf(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i1 = api.androidx.collection.ContainerHelpers.binarySearch(o1, i0, arg2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.java.lang.Object) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = i1 + 1;
                case 7:
                    if (i2 >= i0) { block = 12; continue; }
                case 8:
                    o3 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != arg2) { block = 12; continue; }
                case 9:
                    o3 = ((api.androidx.collection.ArraySet) self).mArray;
                    o3 = ((Object[]) o3)[i2];
                    i3 = ((api.java.lang.Object) arg1).$equals(o3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 12:
                    i1 = i1 + -1;
                case 13:
                    if (i1 < 0) { block = 18; continue; }
                case 14:
                    o0 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != arg2) { block = 18; continue; }
                case 15:
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    return i1;
                case 17:
                    i1 = i1 + -1;
                    block = 13; continue;
                case 18:
                    iA1 = ~i2;
                    return iA1;
            }
        }
    }

    /** indexOfNull()I */
    public static int indexOfNull(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    o1 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i2 = 0;
                    o2 = null;
                    i1 = api.androidx.collection.ContainerHelpers.binarySearch(o1, i0, i2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = i1 + 1;
                case 7:
                    if (i2 >= i0) { block = 12; continue; }
                case 8:
                    o3 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != 0) { block = 12; continue; }
                case 9:
                    o3 = ((api.androidx.collection.ArraySet) self).mArray;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 12:
                    i1 = i1 + -1;
                case 13:
                    if (i1 < 0) { block = 18; continue; }
                case 14:
                    o0 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return i1;
                case 17:
                    i1 = i1 + -1;
                    block = 13; continue;
                case 18:
                    i0 = ~i2;
                    return i0;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.collection.ArraySet) self).indexOfNull();
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) arg1).$hashCode();
                    i2 = ((api.androidx.collection.ArraySet) self).indexOf(arg1, i1);
                    i7 = i2;
                    i2 = i1;
                    i1 = i7;
                case 3:
                    if (i1 < 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = ~i1;
                    i3 = ((api.androidx.collection.ArraySet) self).mSize;
                    o4 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i3 < i5) { block = 14; continue; }
                case 6:
                    i5 = 8;
                    if (i3 < i5) { block = 8; continue; }
                case 7:
                    i5 = i3 >> 1;
                    i5 = i5 + i3;
                    block = 11; continue;
                case 8:
                    i6 = 4;
                    if (i3 < i6) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i5 = i6;
                case 11:
                    o3 = ((api.androidx.collection.ArraySet) self).mArray;
                    ((api.androidx.collection.ArraySet) self).allocArrays(i5);
                    o5 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i6 = java.lang.reflect.Array.getLength(o5);
                    if (i6 <= 0) { block = 13; continue; }
                case 12:
                    i6 = java.lang.reflect.Array.getLength(o4);
                    api.java.lang.System.arraycopy(o4, i0, o5, i0, i6);
                    o5 = ((api.androidx.collection.ArraySet) self).mArray;
                    i6 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i0, o5, i0, i6);
                case 13:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    api.androidx.collection.ArraySet.freeArrays(o4, o3, i0);
                case 14:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i1 >= i0) { block = 16; continue; }
                case 15:
                    o3 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i4 = i1 + 1;
                    i0 = i0 - i1;
                    api.java.lang.System.arraycopy(o3, i1, o3, i4, i0);
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    i3 = ((api.androidx.collection.ArraySet) self).mSize;
                    i3 = i3 - i1;
                    api.java.lang.System.arraycopy(o0, i1, o0, i4, i3);
                case 16:
                    o0 = ((api.androidx.collection.ArraySet) self).mHashes;
                    ((int[]) o0)[i1] = i2;
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    ((Object[]) o0)[i1] = arg1;
                    iA1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i0 = 1;
                    iA1 = iA1 + i0;
                    ((api.androidx.collection.ArraySet) self).mSize = iA1;
                    return i0;
            }
        }
    }

    /** addAll(Landroidx/collection/ArraySet;)V */
    public static void addAll(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) arg1).mSize;
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i1 = i1 + i0;
                    ((api.androidx.collection.ArraySet) self).ensureCapacity(i1);
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.collection.ArraySet) arg1).mHashes;
                    o3 = ((api.androidx.collection.ArraySet) self).mHashes;
                    api.java.lang.System.arraycopy(o1, i2, o3, i2, i0);
                    arg1 = ((api.androidx.collection.ArraySet) arg1).mArray;
                    o1 = ((api.androidx.collection.ArraySet) self).mArray;
                    api.java.lang.System.arraycopy(arg1, i2, o1, i2, i0);
                    ((api.androidx.collection.ArraySet) self).mSize = i0;
                    block = 5; continue;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.collection.ArraySet) arg1).valueAt(i2);
                    ((api.androidx.collection.ArraySet) self).add(o1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    i1 = ((api.java.util.Collection) arg1).size();
                    i0 = i0 + i1;
                    ((api.androidx.collection.ArraySet) self).ensureCapacity(i0);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i1 = ((api.androidx.collection.ArraySet) self).add(o1);
                    i0 = i0 | i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.collection.ArraySet) self).mHashes;
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    api.androidx.collection.ArraySet.freeArrays(o1, o2, i0);
                    o0 = api.androidx.collection.ArraySet.INT;
                    ((api.androidx.collection.ArraySet) self).mHashes = o0;
                    o0 = api.androidx.collection.ArraySet.OBJECT;
                    ((api.androidx.collection.ArraySet) self).mArray = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.collection.ArraySet) self).mSize = i0;
                case 2:
                    return;
            }
        }
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.ArraySet) self).indexOf(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i0 = ((api.androidx.collection.ArraySet) self).contains(o0);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** ensureCapacity(I)V */
    public static void ensureCapacity(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= arg1) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.collection.ArraySet) self).mArray;
                    ((api.androidx.collection.ArraySet) self).allocArrays(arg1);
                    arg1 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (arg1 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o0, i3, o2, i3, arg1);
                    oA1 = ((api.androidx.collection.ArraySet) self).mArray;
                    i2 = ((api.androidx.collection.ArraySet) self).mSize;
                    api.java.lang.System.arraycopy(o1, i3, oA1, i3, i2);
                case 3:
                    arg1 = ((api.androidx.collection.ArraySet) self).mSize;
                    api.androidx.collection.ArraySet.freeArrays(o0, o1, arg1);
                case 4:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.java.util.Set ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    i1 = ((api.androidx.collection.ArraySet) self).size();
                    i3 = ((api.java.util.Set) arg1).size();
                    if (i1 == i3) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i1 = i2;
                case 6:
                    try {
                        i3 = ((api.androidx.collection.ArraySet) self).mSize;
                        if (i1 >= i3) { block = 11; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.collection.ArraySet) self).valueAt(i1);
                        i3 = ((api.java.util.Set) arg1).contains(o3);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 11:
                    return i0;
                case 12:
                    return i2;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i4 = ((int[]) o0)[i2];
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return i3;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.collection.ArraySet) self).indexOfNull();
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) arg1).$hashCode();
                    iA1 = ((api.androidx.collection.ArraySet) self).indexOf(arg1, i0);
                case 3:
                    return iA1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 > 0) { block = 2; continue; }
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
        o0 = ((api.androidx.collection.ArraySet) self).getCollection();
        o0 = ((api.androidx.collection.MapCollections) o0).getKeySet();
        o0 = ((api.java.util.Set) o0).iterator();
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.ArraySet) self).indexOf(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.ArraySet) self).removeAt(iA1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** removeAll(Landroidx/collection/ArraySet;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) arg1).mSize;
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((api.androidx.collection.ArraySet) arg1).valueAt(i3);
                    ((api.androidx.collection.ArraySet) self).remove(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i1 == iA1) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    return i2;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i1 = ((api.androidx.collection.ArraySet) self).remove(o1);
                    i0 = i0 | i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** removeAt(I)Ljava/lang/Object; */
    public static Object removeAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    o1 = ((Object[]) o0)[arg1];
                    i2 = ((api.androidx.collection.ArraySet) self).mSize;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 > i4) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.collection.ArraySet) self).mHashes;
                    api.androidx.collection.ArraySet.freeArrays(oA1, o0, i2);
                    oA1 = api.androidx.collection.ArraySet.INT;
                    ((api.androidx.collection.ArraySet) self).mHashes = oA1;
                    oA1 = api.androidx.collection.ArraySet.OBJECT;
                    ((api.androidx.collection.ArraySet) self).mArray = oA1;
                    ((api.androidx.collection.ArraySet) self).mSize = i3;
                    block = 13; continue;
                case 2:
                    o5 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = 8;
                    if (i6 <= i7) { block = 10; continue; }
                case 3:
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i6 = i6 / 3;
                    if (i2 >= i6) { block = 10; continue; }
                case 4:
                    if (i2 <= i7) { block = 6; continue; }
                case 5:
                    i6 = i2 >> 1;
                    i7 = i2 + i6;
                case 6:
                    ((api.androidx.collection.ArraySet) self).allocArrays(i7);
                    i2 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = i2 - i4;
                    ((api.androidx.collection.ArraySet) self).mSize = i2;
                    if (arg1 <= 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.collection.ArraySet) self).mHashes;
                    api.java.lang.System.arraycopy(o5, i3, o2, i3, arg1);
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    api.java.lang.System.arraycopy(o0, i3, o2, i3, arg1);
                case 8:
                    i2 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (arg1 >= i2) { block = 13; continue; }
                case 9:
                    i3 = arg1 + 1;
                    o4 = ((api.androidx.collection.ArraySet) self).mHashes;
                    i2 = i2 - arg1;
                    api.java.lang.System.arraycopy(o5, i3, o4, arg1, i2);
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    i4 = ((api.androidx.collection.ArraySet) self).mSize;
                    i4 = i4 - arg1;
                    api.java.lang.System.arraycopy(o0, i3, o2, arg1, i4);
                    block = 13; continue;
                case 10:
                    i2 = i2 - i4;
                    ((api.androidx.collection.ArraySet) self).mSize = i2;
                    if (arg1 >= i2) { block = 12; continue; }
                case 11:
                    i0 = arg1 + 1;
                    i2 = i2 - arg1;
                    api.java.lang.System.arraycopy(o5, i0, o5, arg1, i2);
                    o2 = ((api.androidx.collection.ArraySet) self).mArray;
                    i3 = ((api.androidx.collection.ArraySet) self).mSize;
                    i3 = i3 - arg1;
                    api.java.lang.System.arraycopy(o2, i0, o2, arg1, i3);
                case 12:
                    oA1 = ((api.androidx.collection.ArraySet) self).mArray;
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) oA1)[i0] = o2;
                case 13:
                    return o1;
            }
        }
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.collection.ArraySet) self).mArray;
                    o3 = ((Object[]) o3)[i0];
                    i3 = ((api.java.util.Collection) arg1).contains(o3);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.collection.ArraySet) self).removeAt(i0);
                    i2 = i1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.collection.ArraySet) self).mSize;
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        i0 = ((api.androidx.collection.ArraySet) self).mSize;
        o1 = new api.java.lang.Object[i0];
        o2 = ((api.androidx.collection.ArraySet) self).mArray;
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(o2, i3, o1, i3, i0);
        return o1;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    i0 = ((api.androidx.collection.ArraySet) self).mSize;
                    arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                case 2:
                    o0 = ((api.androidx.collection.ArraySet) self).mArray;
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o0, i2, arg1, i2, i1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((Object[]) arg1)[i1] = o0;
                case 4:
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.ArraySet) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "{}";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.androidx.collection.ArraySet) self).mSize;
                    i1 = i1 * 14;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.androidx.collection.ArraySet) self).mSize;
                    if (i1 >= i2) { block = 10; continue; }
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    o2 = ((api.androidx.collection.ArraySet) self).valueAt(i1);
                    if (o2 == self) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    block = 9; continue;
                case 8:
                    o2 = "(this Set)";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 9:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 10:
                    i1 = 125;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** valueAt(I)Ljava/lang/Object; */
    public static Object valueAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.collection.ArraySet) self).mArray;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }
}
