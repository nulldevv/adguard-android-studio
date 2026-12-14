package lowered.androidx.collection;

/** androidx.collection.LruCache */
public final class LruCache {
    public int createCount;
    public int evictionCount;
    public int hitCount;
    /** Ljava/util/LinkedHashMap; */
    public Object map;
    public int maxSize;
    public int missCount;
    public int putCount;
    public int size;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.LruCache) self).maxSize = arg1;
                    oA1 = api.java.util.LinkedHashMap.$allocate();
                    i0 = 0x3f400000;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.LinkedHashMap) oA1).$init(i2, Float.intBitsToFloat(i0), i1);
                    ((api.androidx.collection.LruCache) self).map = oA1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "maxSize <= 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** safeSizeOf(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int safeSizeOf(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.LruCache) self).sizeOf(arg1, arg2);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Negative size: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "=";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** create(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object create(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** createCount()I */
    public static int createCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).createCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void entryRemoved(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }

    /** evictAll()V */
    public static void evictAll(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.collection.LruCache) self).trimToSize(i0);
        return;
    }

    /** evictionCount()I */
    public static int evictionCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).evictionCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 21; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        o0 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.androidx.collection.LruCache) self).hitCount;
                        iA1 = iA1 + 1;
                        ((api.androidx.collection.LruCache) self).hitCount = iA1;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).missCount;
                        i0 = i0 + 1;
                        ((api.androidx.collection.LruCache) self).missCount = i0;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o0 = ((api.androidx.collection.LruCache) self).create(arg1);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 8:
                    bridge.Runtime.lock(self);
                case 9:
                    try {
                        i1 = ((api.androidx.collection.LruCache) self).createCount;
                        i1 = i1 + 1;
                        ((api.androidx.collection.LruCache) self).createCount = i1;
                        o1 = ((api.androidx.collection.LruCache) self).map;
                        o1 = ((api.java.util.AbstractMap) o1).put(arg1, o0);
                        if (o1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.androidx.collection.LruCache) self).map;
                        ((api.java.util.AbstractMap) o2).put(arg1, o1);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        i2 = ((api.androidx.collection.LruCache) self).size;
                        i3 = ((api.androidx.collection.LruCache) self).safeSizeOf(arg1, o0);
                        i2 = i2 + i3;
                        ((api.androidx.collection.LruCache) self).size = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.collection.LruCache) self).entryRemoved(i2, arg1, o0, o1);
                    return o1;
                case 16:
                    iA1 = ((api.androidx.collection.LruCache) self).maxSize;
                    ((api.androidx.collection.LruCache) self).trimToSize(iA1);
                    return o0;
                case 17:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    throw (Throwable) arg1;
                case 19:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    throw (Throwable) arg1;
                case 21:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "key == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** hitCount()I */
    public static int hitCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).hitCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** maxSize()I */
    public static int maxSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).maxSize;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** missCount()I */
    public static int missCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).missCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    if (arg2 == null) { block = 12; continue; }
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).putCount;
                        i0 = i0 + 1;
                        ((api.androidx.collection.LruCache) self).putCount = i0;
                        i0 = ((api.androidx.collection.LruCache) self).size;
                        i1 = ((api.androidx.collection.LruCache) self).safeSizeOf(arg1, arg2);
                        i0 = i0 + i1;
                        ((api.androidx.collection.LruCache) self).size = i0;
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        o0 = ((api.java.util.AbstractMap) o0).put(arg1, arg2);
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.androidx.collection.LruCache) self).size;
                        i2 = ((api.androidx.collection.LruCache) self).safeSizeOf(arg1, o0);
                        i1 = i1 - i2;
                        ((api.androidx.collection.LruCache) self).size = i1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.collection.LruCache) self).entryRemoved(i1, arg1, o0, arg2);
                case 9:
                    iA1 = ((api.androidx.collection.LruCache) self).maxSize;
                    ((api.androidx.collection.LruCache) self).trimToSize(iA1);
                    return o0;
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "key == null || value == null";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** putCount()I */
    public static int putCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).putCount;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        o0 = ((api.java.util.AbstractMap) o0).remove(arg1);
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.androidx.collection.LruCache) self).size;
                        i2 = ((api.androidx.collection.LruCache) self).safeSizeOf(arg1, o0);
                        i1 = i1 - i2;
                        ((api.androidx.collection.LruCache) self).size = i1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.collection.LruCache) self).entryRemoved(i1, arg1, o0, o2);
                case 8:
                    return o0;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "key == null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** resize(I)V */
    public static void resize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 7; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        ((api.androidx.collection.LruCache) self).maxSize = arg1;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.androidx.collection.LruCache) self).trimToSize(arg1);
                    return;
                case 4:
                    oA1 = caughtError;
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    throw (Throwable) oA1;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "maxSize <= 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).size;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int sizeOf(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** snapshot()Ljava/util/Map; */
    public static Object snapshot(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.java.util.LinkedHashMap.$allocate();
                        o1 = ((api.androidx.collection.LruCache) self).map;
                        ((api.java.util.LinkedHashMap) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).hitCount;
                        i1 = ((api.androidx.collection.LruCache) self).missCount;
                        i1 = i1 + i0;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = i0 * 100;
                        i0 = i0 / i1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.util.Locale.US;
                        o2 = "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]";
                        i3 = ((api.androidx.collection.LruCache) self).maxSize;
                        o3 = api.java.lang.Integer.valueOf(i3);
                        i4 = ((api.androidx.collection.LruCache) self).hitCount;
                        o4 = api.java.lang.Integer.valueOf(i4);
                        i5 = ((api.androidx.collection.LruCache) self).missCount;
                        o5 = api.java.lang.Integer.valueOf(i5);
                        o0 = api.java.lang.Integer.valueOf(i0);
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o0};
                        o0 = api.java.lang.String.format(o1, o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** trimToSize(I)V */
    public static void trimToSize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).size;
                        if (i0 < 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        i0 = ((api.java.util.AbstractMap) o0).isEmpty();
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).size;
                        if (i0 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.androidx.collection.LruCache) self).size;
                        if (i0 <= arg1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        i0 = ((api.java.util.AbstractMap) o0).isEmpty();
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.androidx.collection.LruCache) self).map;
                        o0 = ((api.java.util.LinkedHashMap) o0).entrySet();
                        o0 = ((api.java.util.Set) o0).iterator();
                        o0 = ((api.java.util.Iterator) o0).next();
                        o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                        o1 = ((api.java.util.Map$Entry) o0).getKey();
                        o0 = ((api.java.util.Map$Entry) o0).getValue();
                        o2 = ((api.androidx.collection.LruCache) self).map;
                        ((api.java.util.AbstractMap) o2).remove(o1);
                        i2 = ((api.androidx.collection.LruCache) self).size;
                        i3 = ((api.androidx.collection.LruCache) self).safeSizeOf(o1, o0);
                        i2 = i2 - i3;
                        ((api.androidx.collection.LruCache) self).size = i2;
                        i2 = ((api.androidx.collection.LruCache) self).evictionCount;
                        i3 = 1;
                        i2 = i2 + i3;
                        ((api.androidx.collection.LruCache) self).evictionCount = i2;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.collection.LruCache) self).entryRemoved(i3, o1, o0, o2);
                    block = 0; continue;
                case 11:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        oA1 = api.java.lang.IllegalStateException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = ((api.java.lang.Object) self).$getClass();
                        o1 = ((api.java.lang.Class) o1).getName();
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ".sizeOf() is reporting inconsistent results!";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.IllegalStateException) oA1).$init(o0);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    throw (Throwable) oA1;
            }
        }
    }
}
