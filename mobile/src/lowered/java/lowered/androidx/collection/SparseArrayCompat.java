package lowered.androidx.collection;

/** androidx.collection.SparseArrayCompat */
public final class SparseArrayCompat {
    /** Ljava/lang/Object; */
    public static Object DELETED;
    public boolean mGarbage;
    /** [I */
    public int[] mKeys;
    public int mSize;
    /** [Ljava/lang/Object; */
    public Object[] mValues;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.collection.SparseArrayCompat.DELETED = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.androidx.collection.SparseArrayCompat) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.collection.SparseArrayCompat) self).mGarbage = i0;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_INTS;
                    ((api.androidx.collection.SparseArrayCompat) self).mKeys = oA1;
                    oA1 = api.androidx.collection.ContainerHelpers.EMPTY_OBJECTS;
                    ((api.androidx.collection.SparseArrayCompat) self).mValues = oA1;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.collection.ContainerHelpers.idealIntArraySize(arg1);
                    o0 = new int[arg1];
                    ((api.androidx.collection.SparseArrayCompat) self).mKeys = o0;
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.androidx.collection.SparseArrayCompat) self).mValues = oA1;
                case 3:
                    return;
            }
        }
    }

    /** gc()V */
    public static void gc(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    if (i4 >= i0) { block = 7; continue; }
                case 2:
                    o6 = ((Object[]) o2)[i4];
                    o7 = api.androidx.collection.SparseArrayCompat.DELETED;
                    if (o6 == o7) { block = 6; continue; }
                case 3:
                    if (i4 == i5) { block = 5; continue; }
                case 4:
                    i7 = ((int[]) o1)[i4];
                    ((int[]) o1)[i5] = i7;
                    ((Object[]) o2)[i5] = o6;
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o2)[i4] = o6;
                case 5:
                    i5 = i5 + 1;
                case 6:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 7:
                    ((api.androidx.collection.SparseArrayCompat) self).mGarbage = i3;
                    ((api.androidx.collection.SparseArrayCompat) self).mSize = i5;
                    return;
            }
        }
    }

    /** append(ILjava/lang/Object;)V */
    public static void append(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i2 = i0 + -1;
                    i1 = ((int[]) o1)[i2];
                    if (arg1 > i1) { block = 3; continue; }
                case 2:
                    ((api.androidx.collection.SparseArrayCompat) self).put(arg1, arg2);
                    return;
                case 3:
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 6:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i1) { block = 8; continue; }
                case 7:
                    i1 = i0 + 1;
                    i1 = api.androidx.collection.ContainerHelpers.idealIntArraySize(i1);
                    o2 = new int[i1];
                    o1 = new api.java.lang.Object[i1];
                    o3 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = 0;
                    o5 = null;
                    api.java.lang.System.arraycopy(o3, i5, o2, i5, i4);
                    o3 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i5, o1, i5, i4);
                    ((api.androidx.collection.SparseArrayCompat) self).mKeys = o2;
                    ((api.androidx.collection.SparseArrayCompat) self).mValues = o1;
                case 8:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    ((int[]) o1)[i0] = arg1;
                    oA1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    ((Object[]) oA1)[i0] = arg2;
                    i0 = i0 + 1;
                    ((api.androidx.collection.SparseArrayCompat) self).mSize = i0;
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o1)[i3] = o4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.collection.SparseArrayCompat) self).mSize = i2;
                    ((api.androidx.collection.SparseArrayCompat) self).mGarbage = i2;
                    return;
            }
        }
    }

    /** clone()Landroidx/collection/SparseArrayCompat; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.androidx.collection.SparseArrayCompat.class);
                        o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                        o1 = ((api.arrays.int$1) o1).$clone();
                        o1 = bridge.Runtime.cast(o1, int[].class);
                        ((api.androidx.collection.SparseArrayCompat) o0).mKeys = o1;
                        o1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                        o1 = ((api.arrays.api_java_lang_Object$1) o1).$clone();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Object[].class);
                        ((api.androidx.collection.SparseArrayCompat) o0).mValues = o1;
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.SparseArrayCompat) self).$clone();
        return o0;
    }

    /** containsKey(I)Z */
    public static int containsKey(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) self).indexOfKey(arg1);
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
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
                    iA1 = ((api.androidx.collection.SparseArrayCompat) self).indexOfValue(arg1);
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

    /** delete(I)V */
    public static void delete(Object self, int arg1) throws Throwable {
        ((api.androidx.collection.SparseArrayCompat) self).remove(arg1);
        return;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.collection.SparseArrayCompat) self).get(arg1, o0);
        return oA1;
    }

    /** get(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object get$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    arg1 = api.androidx.collection.ContainerHelpers.binarySearch(o0, i1, arg1);
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    oA1 = ((Object[]) o0)[arg1];
                    o0 = api.androidx.collection.SparseArrayCompat.DELETED;
                    if (oA1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return oA1;
                case 4:
                    return arg2;
            }
        }
    }

    /** indexOfKey(I)I */
    public static int indexOfKey(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    arg1 = api.androidx.collection.ContainerHelpers.binarySearch(o0, i1, arg1);
                    return arg1;
            }
        }
    }

    /** indexOfValue(Ljava/lang/Object;)I */
    public static int indexOfValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    if (i0 >= i1) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 != arg1) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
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
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).size();
                    if (i0 != 0) { block = 2; continue; }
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

    /** keyAt(I)I */
    public static int keyAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
            }
        }
    }

    /** put(ILjava/lang/Object;)V */
    public static void put(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    i0 = api.androidx.collection.ContainerHelpers.binarySearch(o0, i1, arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    ((Object[]) oA1)[i0] = arg2;
                    block = 13; continue;
                case 2:
                    i0 = ~i0;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    if (i0 >= i1) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o3 = ((Object[]) o2)[i0];
                    o4 = api.androidx.collection.SparseArrayCompat.DELETED;
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    ((int[]) o1)[i0] = arg1;
                    ((Object[]) o2)[i0] = arg2;
                    return;
                case 5:
                    i2 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    if (i1 < i2) { block = 8; continue; }
                case 7:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    i0 = api.androidx.collection.ContainerHelpers.binarySearch(o0, i1, arg1);
                    i0 = ~i0;
                case 8:
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    if (i1 < i2) { block = 10; continue; }
                case 9:
                    i1 = i1 + 1;
                    i1 = api.androidx.collection.ContainerHelpers.idealIntArraySize(i1);
                    o2 = new int[i1];
                    o1 = new api.java.lang.Object[i1];
                    o3 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = 0;
                    o5 = null;
                    api.java.lang.System.arraycopy(o3, i5, o2, i5, i4);
                    o3 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    api.java.lang.System.arraycopy(o3, i5, o1, i5, i4);
                    ((api.androidx.collection.SparseArrayCompat) self).mKeys = o2;
                    ((api.androidx.collection.SparseArrayCompat) self).mValues = o1;
                case 10:
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    i2 = i1 - i0;
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i3 = i0 + 1;
                    i1 = i1 - i0;
                    api.java.lang.System.arraycopy(o2, i0, o2, i3, i1);
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    i2 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    i2 = i2 - i0;
                    api.java.lang.System.arraycopy(o1, i0, o1, i3, i2);
                case 12:
                    o1 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    ((int[]) o1)[i0] = arg1;
                    oA1 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    ((Object[]) oA1)[i0] = arg2;
                    arg1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    arg1 = arg1 + 1;
                    ((api.androidx.collection.SparseArrayCompat) self).mSize = arg1;
                case 13:
                    return;
            }
        }
    }

    /** putAll(Landroidx/collection/SparseArrayCompat;)V */
    public static void putAll(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.androidx.collection.SparseArrayCompat) arg1).keyAt(i1);
                    o3 = ((api.androidx.collection.SparseArrayCompat) arg1).valueAt(i1);
                    ((api.androidx.collection.SparseArrayCompat) self).put(i2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** putIfAbsent(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object putIfAbsent(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).get(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).put(arg1, arg2);
                case 2:
                    return o0;
            }
        }
    }

    /** remove(I)V */
    public static void remove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mKeys;
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    arg1 = api.androidx.collection.ContainerHelpers.binarySearch(o0, i1, arg1);
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o1 = ((Object[]) o0)[arg1];
                    o2 = api.androidx.collection.SparseArrayCompat.DELETED;
                    if (o1 == o2) { block = 3; continue; }
                case 2:
                    ((Object[]) o0)[arg1] = o2;
                    arg1 = 1;
                    ((api.androidx.collection.SparseArrayCompat) self).mGarbage = arg1;
                case 3:
                    return;
            }
        }
    }

    /** remove(ILjava/lang/Object;)Z */
    public static int remove$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) self).indexOfKey(arg1);
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).valueAt(arg1);
                    if (arg2 == o0) { block = 4; continue; }
                case 2:
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.Object) arg2).$equals(o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.collection.SparseArrayCompat) self).removeAt(arg1);
                    arg1 = 1;
                    return arg1;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** removeAt(I)V */
    public static void removeAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o1 = ((Object[]) o0)[arg1];
                    o2 = api.androidx.collection.SparseArrayCompat.DELETED;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    ((Object[]) o0)[arg1] = o2;
                    arg1 = 1;
                    ((api.androidx.collection.SparseArrayCompat) self).mGarbage = arg1;
                case 2:
                    return;
            }
        }
    }

    /** removeAtRange(II)V */
    public static void removeAtRange(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    arg2 = arg2 + arg1;
                    arg2 = api.java.lang.Math.min(i0, arg2);
                case 1:
                    if (arg1 >= arg2) { block = 3; continue; }
                case 2:
                    ((api.androidx.collection.SparseArrayCompat) self).removeAt(arg1);
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** replace(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object replace(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) self).indexOfKey(arg1);
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o1 = ((Object[]) o0)[arg1];
                    ((Object[]) o0)[arg1] = arg2;
                    return o1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** replace(ILjava/lang/Object;Ljava/lang/Object;)Z */
    public static int replace$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) self).indexOfKey(arg1);
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    o0 = ((Object[]) o0)[arg1];
                    if (o0 == arg2) { block = 4; continue; }
                case 2:
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.Object) arg2).$equals(o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    ((Object[]) arg2)[arg1] = arg3;
                    arg1 = 1;
                    return arg1;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** setValueAt(ILjava/lang/Object;)V */
    public static void setValueAt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    ((Object[]) o0)[arg1] = arg2;
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    return i0;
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
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).size();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    o0 = "{}";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    i1 = i1 * 28;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.androidx.collection.SparseArrayCompat) self).mSize;
                    if (i1 >= i2) { block = 10; continue; }
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    i2 = ((api.androidx.collection.SparseArrayCompat) self).keyAt(i1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    i2 = 61;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    o2 = ((api.androidx.collection.SparseArrayCompat) self).valueAt(i1);
                    if (o2 == self) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    block = 9; continue;
                case 8:
                    o2 = "(this Map)";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 9:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 10:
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
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SparseArrayCompat) self).mGarbage;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SparseArrayCompat) self).gc();
                case 2:
                    o0 = ((api.androidx.collection.SparseArrayCompat) self).mValues;
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
            }
        }
    }
}
