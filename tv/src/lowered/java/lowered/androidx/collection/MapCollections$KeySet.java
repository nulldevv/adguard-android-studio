package lowered.androidx.collection;

/** androidx.collection.MapCollections$KeySet */
public final class MapCollections$KeySet {
    /** Landroidx/collection/MapCollections; */
    public Object this$0;

    /** <init>(Landroidx/collection/MapCollections;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.MapCollections$KeySet) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        ((api.androidx.collection.MapCollections) o0).colClear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    iA1 = ((api.androidx.collection.MapCollections) o0).colIndexOfKey(arg1);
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
        int iA1 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        o0 = ((api.androidx.collection.MapCollections) o0).colGetMap();
        iA1 = api.androidx.collection.MapCollections.containsAllHelper(o0, arg1);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.collection.MapCollections.equalsSetHelper(self, arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    o3 = ((api.androidx.collection.MapCollections) o3).colGetEntry(i0, i1);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    i3 = i1;
                    block = 5; continue;
                case 4:
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                case 5:
                    i2 = i2 + i3;
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return i2;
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
                    o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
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

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.collection.MapCollections$ArrayIterator.$allocate();
        o1 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        i2 = 0;
        o2 = null;
        ((api.androidx.collection.MapCollections$ArrayIterator) o0).$init(o1, i2);
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    iA1 = ((api.androidx.collection.MapCollections) o0).colIndexOfKey(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
                    ((api.androidx.collection.MapCollections) o0).colRemoveAt(iA1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        o0 = ((api.androidx.collection.MapCollections) o0).colGetMap();
        iA1 = api.androidx.collection.MapCollections.removeAllHelper(o0, arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        o0 = ((api.androidx.collection.MapCollections) o0).colGetMap();
        iA1 = api.androidx.collection.MapCollections.retainAllHelper(o0, arg1);
        return iA1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        i1 = 0;
        o1 = null;
        o0 = ((api.androidx.collection.MapCollections) o0).toArrayHelper(i1);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.collection.MapCollections$KeySet) self).this$0;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.collection.MapCollections) o0).toArrayHelper(arg1, i1);
        return arg1;
    }
}
