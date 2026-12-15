package lowered.androidx.collection;

/** SimpleArrayMap.java (androidx.collection.SimpleArrayMap) */
public final class SimpleArrayMap {
    public static final int BASE_SIZE = 4;
    public static final int CACHE_SIZE = 10;
    public static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
    public static final boolean DEBUG = false;
    public static final String TAG = "ArrayMap";
    /** [Ljava/lang/Object; */
    public static Object[] mBaseCache;
    public static int mBaseCacheSize;
    /** [Ljava/lang/Object; */
    public static Object[] mTwiceBaseCache;
    public static int mTwiceBaseCacheSize;
    /** [Ljava/lang/Object; */
    public Object[] mArray;
    /** [I */
    public int[] mHashes;
    public int mSize;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.collection.ContainerHelpers.EMPTY_INTS;
        ((api.androidx.collection.SimpleArrayMap) self).mHashes = o0;
        o0 = api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS;
        ((api.androidx.collection.SimpleArrayMap) self).mArray = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.collection.SimpleArrayMap) self).mSize = i0;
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
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_INTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mHashes = oA1;
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mArray = oA1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.collection.SimpleArrayMap) self).allocArrays(arg1);
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.collection.SimpleArrayMap) self).mSize = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/collection/SimpleArrayMap;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.collection.SimpleArrayMap) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SimpleArrayMap) self).putAll(arg1);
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
                    o0 = api.androidx.collection.SimpleArrayMap.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o4 = api.androidx.collection.SimpleArrayMap.mTwiceBaseCache;
                        if (o4 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) self).mArray = o4;
                        oA1 = ((Object[]) o4)[i2];
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Object[].class);
                        api.androidx.collection.SimpleArrayMap.mTwiceBaseCache = oA1;
                        oA1 = ((Object[]) o4)[i3];
                        oA1 = bridge.Runtime.cast(oA1, int[].class);
                        ((api.androidx.collection.SimpleArrayMap) self).mHashes = oA1;
                        ((Object[]) o4)[i3] = o1;
                        ((Object[]) o4)[i2] = o1;
                        arg1 = api.androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize;
                        arg1 = arg1 - i3;
                        api.androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = arg1;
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
                    o0 = api.androidx.collection.SimpleArrayMap.class;
                    bridge.Runtime.lock(o0);
                case 10:
                    try {
                        o4 = api.androidx.collection.SimpleArrayMap.mBaseCache;
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        ((api.androidx.collection.SimpleArrayMap) self).mArray = o4;
                        oA1 = ((Object[]) o4)[i2];
                        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Object[].class);
                        api.androidx.collection.SimpleArrayMap.mBaseCache = oA1;
                        oA1 = ((Object[]) o4)[i3];
                        oA1 = bridge.Runtime.cast(oA1, int[].class);
                        ((api.androidx.collection.SimpleArrayMap) self).mHashes = oA1;
                        ((Object[]) o4)[i3] = o1;
                        ((Object[]) o4)[i2] = o1;
                        arg1 = api.androidx.collection.SimpleArrayMap.mBaseCacheSize;
                        arg1 = arg1 - i3;
                        api.androidx.collection.SimpleArrayMap.mBaseCacheSize = arg1;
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
                    ((api.androidx.collection.SimpleArrayMap) self).mHashes = o0;
                    arg1 = arg1 << i3;
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.androidx.collection.SimpleArrayMap) self).mArray = oA1;
                    return;
            }
        }
    }

    /** binarySearchHashes([III)I */
    public static int binarySearchHashes(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA0 = api.androidx.collection.ContainerHelpers.binarySearch(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    arg1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) arg1).$init();
                    throw (Throwable) arg1;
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
                    o0 = api.androidx.collection.SimpleArrayMap.class;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        i1 = api.androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize;
                        if (i1 >= i5) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.collection.SimpleArrayMap.mTwiceBaseCache;
                        ((Object[]) arg2)[i4] = o1;
                        ((Object[]) arg2)[i6] = arg1;
                        iA0 = arg3 << 1;
                        iA0 = iA0 - i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (iA0 < i3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((Object[]) arg2)[iA0] = o2;
                        iA0 = iA0 + -1;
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
                        api.androidx.collection.SimpleArrayMap.mTwiceBaseCache = arg2;
                        iA0 = api.androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize;
                        iA0 = iA0 + i6;
                        api.androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = iA0;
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
                    o0 = api.androidx.collection.SimpleArrayMap.class;
                    bridge.Runtime.lock(o0);
                case 13:
                    try {
                        i1 = api.androidx.collection.SimpleArrayMap.mBaseCacheSize;
                        if (i1 >= i5) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        o1 = api.androidx.collection.SimpleArrayMap.mBaseCache;
                        ((Object[]) arg2)[i4] = o1;
                        ((Object[]) arg2)[i6] = arg1;
                        iA0 = arg3 << 1;
                        iA0 = iA0 - i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 15:
                    try {
                        if (iA0 < i3) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    try {
                        ((Object[]) arg2)[iA0] = o2;
                        iA0 = iA0 + -1;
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
                        api.androidx.collection.SimpleArrayMap.mBaseCache = arg2;
                        iA0 = api.androidx.collection.SimpleArrayMap.mBaseCacheSize;
                        iA0 = iA0 + i6;
                        api.androidx.collection.SimpleArrayMap.mBaseCacheSize = iA0;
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

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    o3 = api.androidx.collection.ContainerHelpers.EMPTY_INTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mHashes = o3;
                    o3 = api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mArray = o3;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.collection.SimpleArrayMap) self).mSize = i3;
                    api.androidx.collection.SimpleArrayMap.freeArrays(o1, o2, i0);
                case 2:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** containsKey(Ljava/lang/Object;)Z */
    public static int containsKey(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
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

    /** containsValue(Ljava/lang/Object;)Z */
    public static int containsValue(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfValue(arg1);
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

    /** ensureCapacity(I)V */
    public static void ensureCapacity(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 >= arg1) { block = 4; continue; }
                case 1:
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    ((api.androidx.collection.SimpleArrayMap) self).allocArrays(arg1);
                    arg1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (arg1 <= 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o1, i3, oA1, i3, i0);
                    oA1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i4 = i0 << 1;
                    api.java.lang.System.arraycopy(o2, i3, oA1, i3, i4);
                case 3:
                    api.androidx.collection.SimpleArrayMap.freeArrays(o1, o2, i0);
                case 4:
                    arg1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    oA1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null;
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
                    i1 = (arg1 instanceof api.androidx.collection.SimpleArrayMap ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 17; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.collection.SimpleArrayMap.class);
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).size();
                    i3 = ((api.androidx.collection.SimpleArrayMap) arg1).size();
                    if (i1 == i3) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i1 = i2;
                case 6:
                    try {
                        i3 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                        if (i1 >= i3) { block = 15; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.collection.SimpleArrayMap) self).keyAt(i1);
                        o4 = ((api.androidx.collection.SimpleArrayMap) self).valueAt(i1);
                        o5 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o3);
                        if (o4 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 8:
                    try {
                        if (o5 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 9:
                    try {
                        i3 = ((api.androidx.collection.SimpleArrayMap) arg1).containsKey(o3);
                        if (i3 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 10:
                    try {
                        return i2;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.lang.Object) o4).$equals(o5);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 12:
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 15:
                    return i0;
                case 16:
                    return i2;
                case 17:
                    i1 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                    if (i1 == 0) { block = 31; continue; }
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).size();
                    i3 = ((api.java.util.Map) arg1).size();
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = i2;
                case 21:
                    try {
                        i3 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                        if (i1 >= i3) { block = 30; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 22:
                    try {
                        o3 = ((api.androidx.collection.SimpleArrayMap) self).keyAt(i1);
                        o4 = ((api.androidx.collection.SimpleArrayMap) self).valueAt(i1);
                        o5 = ((api.java.util.Map) arg1).get(o3);
                        if (o4 != null) { block = 26; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 23:
                    try {
                        if (o5 != null) { block = 25; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 24:
                    try {
                        i3 = ((api.java.util.Map) arg1).containsKey(o3);
                        if (i3 != 0) { block = 29; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 25:
                    try {
                        return i2;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 26:
                    try {
                        i3 = ((api.java.lang.Object) o4).$equals(o5);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 31; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 27:
                    if (i3 != 0) { block = 29; continue; }
                case 28:
                    return i2;
                case 29:
                    i1 = i1 + 1;
                    block = 21; continue;
                case 30:
                    return i0;
                case 31:
                    return i2;
            }
        }
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.collection.SimpleArrayMap) self).getOrDefault(arg1, o0);
        return arg1;
    }

    /** getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getOrDefault(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    iA1 = iA1 << 1;
                    iA1 = iA1 + 1;
                    arg2 = ((Object[]) arg2)[iA1];
                case 2:
                    return arg2;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i2 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = i3;
                    i6 = i5;
                case 1:
                    if (i5 >= i2) { block = 6; continue; }
                case 2:
                    o7 = ((Object[]) o1)[i4];
                    i8 = ((int[]) o0)[i5];
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    i7 = i3;
                    block = 5; continue;
                case 4:
                    i7 = ((api.java.lang.Object) o7).$hashCode();
                case 5:
                    i7 = i7 ^ i8;
                    i6 = i6 + i7;
                    i5 = i5 + 1;
                    i4 = i4 + 2;
                    block = 1; continue;
                case 6:
                    return i6;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;I)I */
    public static int indexOf(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i1 = api.androidx.collection.SimpleArrayMap.binarySearchHashes(o1, i0, arg2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i3 = i1 << 1;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.java.lang.Object) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = i1 + 1;
                case 7:
                    if (i2 >= i0) { block = 12; continue; }
                case 8:
                    o3 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != arg2) { block = 12; continue; }
                case 9:
                    o3 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i4 = i2 << 1;
                    o3 = ((Object[]) o3)[i4];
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
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != arg2) { block = 18; continue; }
                case 15:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i3 = i1 << 1;
                    o0 = ((Object[]) o0)[i3];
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

    /** indexOfKey(Ljava/lang/Object;)I */
    public static int indexOfKey(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfNull();
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) arg1).$hashCode();
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOf(arg1, i0);
                case 3:
                    return iA1;
            }
        }
    }

    /** indexOfNull()I */
    public static int indexOfNull(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i2 = 0;
                    o2 = null;
                    i1 = api.androidx.collection.SimpleArrayMap.binarySearchHashes(o1, i0, i2);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i3 = i1 << 1;
                    o2 = ((Object[]) o2)[i3];
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = i1 + 1;
                case 7:
                    if (i2 >= i0) { block = 12; continue; }
                case 8:
                    o3 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != 0) { block = 12; continue; }
                case 9:
                    o3 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i4 = i2 << 1;
                    o3 = ((Object[]) o3)[i4];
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
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i3 = i1 << 1;
                    o0 = ((Object[]) o0)[i3];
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

    /** indexOfValue(Ljava/lang/Object;)I */
    public static int indexOfValue(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i0 = i0 * 2;
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i2 = 1;
                    if (arg1 != null) { block = 6; continue; }
                case 1:
                    iA1 = i2;
                case 2:
                    if (iA1 >= i0) { block = 11; continue; }
                case 3:
                    o3 = ((Object[]) o1)[iA1];
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    iA1 = iA1 >> i2;
                    return iA1;
                case 5:
                    iA1 = iA1 + 2;
                    block = 2; continue;
                case 6:
                    i3 = i2;
                case 7:
                    if (i3 >= i0) { block = 11; continue; }
                case 8:
                    o4 = ((Object[]) o1)[i3];
                    i4 = ((api.java.lang.Object) arg1).$equals(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    iA1 = i3 >> 1;
                    return iA1;
                case 10:
                    i3 = i3 + 2;
                    block = 7; continue;
                case 11:
                    iA1 = -1;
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
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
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

    /** keyAt(I)Ljava/lang/Object; */
    public static Object keyAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
        arg1 = arg1 << 1;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.collection.SimpleArrayMap) self).indexOfNull();
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i2 = ((api.java.lang.Object) arg1).$hashCode();
                    i3 = ((api.androidx.collection.SimpleArrayMap) self).indexOf(arg1, i2);
                    i8 = i3;
                    i3 = i2;
                    i2 = i8;
                case 3:
                    if (i2 < 0) { block = 5; continue; }
                case 4:
                    iA1 = i2 << 1;
                    iA1 = iA1 + 1;
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    o1 = ((Object[]) o0)[iA1];
                    ((Object[]) o0)[iA1] = arg2;
                    return o1;
                case 5:
                    i2 = ~i2;
                    o4 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i0 < i5) { block = 16; continue; }
                case 6:
                    i5 = 8;
                    if (i0 < i5) { block = 8; continue; }
                case 7:
                    i5 = i0 >> 1;
                    i5 = i5 + i0;
                    block = 11; continue;
                case 8:
                    i6 = 4;
                    if (i0 < i6) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i5 = i6;
                case 11:
                    o6 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    ((api.androidx.collection.SimpleArrayMap) self).allocArrays(i5);
                    i5 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 != i5) { block = 15; continue; }
                case 12:
                    o5 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i7 = java.lang.reflect.Array.getLength(o5);
                    if (i7 <= 0) { block = 14; continue; }
                case 13:
                    i7 = java.lang.reflect.Array.getLength(o4);
                    api.java.lang.System.arraycopy(o4, i1, o5, i1, i7);
                    o5 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i7 = java.lang.reflect.Array.getLength(o6);
                    api.java.lang.System.arraycopy(o6, i1, o5, i1, i7);
                case 14:
                    api.androidx.collection.SimpleArrayMap.freeArrays(o4, o6, i0);
                    block = 16; continue;
                case 15:
                    arg1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) arg1).$init();
                    throw (Throwable) arg1;
                case 16:
                    if (i2 >= i0) { block = 18; continue; }
                case 17:
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i4 = i2 + 1;
                    i5 = i0 - i2;
                    api.java.lang.System.arraycopy(o1, i2, o1, i4, i5);
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i5 = i2 << 1;
                    i4 = i4 << 1;
                    i6 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i6 = i6 - i2;
                    i6 = i6 << 1;
                    api.java.lang.System.arraycopy(o1, i5, o1, i4, i6);
                case 18:
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i0 != i1) { block = 21; continue; }
                case 19:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i4) { block = 21; continue; }
                case 20:
                    ((int[]) o0)[i2] = i3;
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i2 = i2 << 1;
                    ((Object[]) o0)[i2] = arg1;
                    i2 = i2 + 1;
                    ((Object[]) o0)[i2] = arg2;
                    i1 = i1 + 1;
                    ((api.androidx.collection.SimpleArrayMap) self).mSize = i1;
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 21:
                    arg1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** putAll(Landroidx/collection/SimpleArrayMap;)V */
    public static void putAll(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) arg1).mSize;
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i1 = i1 + i0;
                    ((api.androidx.collection.SimpleArrayMap) self).ensureCapacity(i1);
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.collection.SimpleArrayMap) arg1).mHashes;
                    o3 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    api.java.lang.System.arraycopy(o1, i2, o3, i2, i0);
                    arg1 = ((api.androidx.collection.SimpleArrayMap) arg1).mArray;
                    o1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i3 = i0 << 1;
                    api.java.lang.System.arraycopy(arg1, i2, o1, i2, i3);
                    ((api.androidx.collection.SimpleArrayMap) self).mSize = i0;
                    block = 5; continue;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.collection.SimpleArrayMap) arg1).keyAt(i2);
                    o3 = ((api.androidx.collection.SimpleArrayMap) arg1).valueAt(i2);
                    ((api.androidx.collection.SimpleArrayMap) self).put(o1, o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object putIfAbsent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).get(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).put(arg1, arg2);
                case 2:
                    return o0;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.collection.SimpleArrayMap) self).removeAt(iA1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** remove(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int remove$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
                    if (iA1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).valueAt(iA1);
                    if (arg2 == o0) { block = 4; continue; }
                case 2:
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.Object) arg2).$equals(o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.collection.SimpleArrayMap) self).removeAt(iA1);
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** removeAt(I)Ljava/lang/Object; */
    public static Object removeAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i1 = arg1 << 1;
                    i2 = i1 + 1;
                    o2 = ((Object[]) o0)[i2];
                    i3 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 > i5) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    api.androidx.collection.SimpleArrayMap.freeArrays(oA1, o0, i3);
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_INTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mHashes = oA1;
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS;
                    ((api.androidx.collection.SimpleArrayMap) self).mArray = oA1;
                    block = 16; continue;
                case 2:
                    i6 = i3 + -1;
                    o7 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i8 = java.lang.reflect.Array.getLength(o7);
                    i9 = 8;
                    if (i8 <= i9) { block = 12; continue; }
                case 3:
                    i8 = java.lang.reflect.Array.getLength(o7);
                    i8 = i8 / 3;
                    if (i3 >= i8) { block = 12; continue; }
                case 4:
                    if (i3 <= i9) { block = 6; continue; }
                case 5:
                    i8 = i3 >> 1;
                    i9 = i3 + i8;
                case 6:
                    ((api.androidx.collection.SimpleArrayMap) self).allocArrays(i9);
                    i8 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i3 != i8) { block = 11; continue; }
                case 7:
                    if (arg1 <= 0) { block = 9; continue; }
                case 8:
                    o8 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    api.java.lang.System.arraycopy(o7, i4, o8, i4, arg1);
                    o8 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    api.java.lang.System.arraycopy(o0, i4, o8, i4, i1);
                case 9:
                    if (arg1 >= i6) { block = 15; continue; }
                case 10:
                    i4 = arg1 + 1;
                    o8 = ((api.androidx.collection.SimpleArrayMap) self).mHashes;
                    i9 = i6 - arg1;
                    api.java.lang.System.arraycopy(o7, i4, o8, arg1, i9);
                    arg1 = i4 << 1;
                    o4 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i5 = i9 << 1;
                    api.java.lang.System.arraycopy(o0, arg1, o4, i1, i5);
                    block = 15; continue;
                case 11:
                    oA1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) oA1).$init();
                    throw (Throwable) oA1;
                case 12:
                    if (arg1 >= i6) { block = 14; continue; }
                case 13:
                    i0 = arg1 + 1;
                    i4 = i6 - arg1;
                    api.java.lang.System.arraycopy(o7, i0, o7, arg1, i4);
                    oA1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i0 = i0 << i5;
                    i4 = i4 << i5;
                    api.java.lang.System.arraycopy(oA1, i0, oA1, i1, i4);
                case 14:
                    oA1 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
                    i0 = i6 << 1;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) oA1)[i0] = o1;
                    i0 = i0 + i5;
                    ((Object[]) oA1)[i0] = o1;
                case 15:
                    i4 = i6;
                case 16:
                    arg1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i3 != arg1) { block = 18; continue; }
                case 17:
                    ((api.androidx.collection.SimpleArrayMap) self).mSize = i4;
                    return o2;
                case 18:
                    oA1 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object replace(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.collection.SimpleArrayMap) self).setValueAt(iA1, arg2);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int replace$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.collection.SimpleArrayMap) self).indexOfKey(arg1);
                    if (iA1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) self).valueAt(iA1);
                    if (o0 == arg2) { block = 4; continue; }
                case 2:
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.Object) arg2).$equals(o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.collection.SimpleArrayMap) self).setValueAt(iA1, arg3);
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setValueAt(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object setValueAt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = arg1 << 1;
        arg1 = arg1 + 1;
        o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
        o1 = ((Object[]) o0)[arg1];
        ((Object[]) o0)[arg1] = arg2;
        return o1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "{}";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i1 = i1 * 28;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    if (i1 >= i2) { block = 13; continue; }
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).keyAt(i1);
                    o3 = "(this Map)";
                    if (o2 == self) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    block = 9; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 9:
                    i2 = 61;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    o2 = ((api.androidx.collection.SimpleArrayMap) self).valueAt(i1);
                    if (o2 == self) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    block = 12; continue;
                case 11:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 12:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 13:
                    i1 = 125;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** valueAt(I)Ljava/lang/Object; */
    public static Object valueAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.collection.SimpleArrayMap) self).mArray;
        arg1 = arg1 << 1;
        arg1 = arg1 + 1;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }
}
