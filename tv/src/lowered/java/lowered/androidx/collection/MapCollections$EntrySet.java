package lowered.androidx.collection;

/** MapCollections.java (androidx.collection.MapCollections$EntrySet) */
public final class MapCollections$EntrySet {
    /** Landroidx/collection/MapCollections; */
    public Object this$0;

    /** <init>(Landroidx/collection/MapCollections;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.MapCollections$EntrySet) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.androidx.collection.MapCollections$EntrySet) self).add(arg1);
        return iA1;
    }

    /** add(Ljava/util/Map$Entry;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.androidx.collection.MapCollections) o2).colPut(o3, o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    iA1 = ((api.androidx.collection.MapCollections) arg1).colGetSize();
                    if (i0 == iA1) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
        ((api.androidx.collection.MapCollections) o0).colClear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Map$Entry ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    o2 = ((api.java.util.Map$Entry) arg1).getKey();
                    i0 = ((api.androidx.collection.MapCollections) o0).colIndexOfKey(o2);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o1 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    i2 = 1;
                    o0 = ((api.androidx.collection.MapCollections) o1).colGetEntry(i0, i2);
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    iA1 = api.androidx.collection.ContainerHelpers.equal(o0, arg1);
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
                    i0 = ((api.androidx.collection.MapCollections$EntrySet) self).contains(o0);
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

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.collection.MapCollections.equalsSetHelper(self, arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i0 < 0) { block = 9; continue; }
                case 2:
                    o4 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    o4 = ((api.androidx.collection.MapCollections) o4).colGetEntry(i0, i2);
                    o5 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
                    o5 = ((api.androidx.collection.MapCollections) o5).colGetEntry(i0, i1);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    i4 = i2;
                    block = 5; continue;
                case 4:
                    i4 = ((api.java.lang.Object) o4).$hashCode();
                case 5:
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    i5 = i2;
                    block = 8; continue;
                case 7:
                    i5 = ((api.java.lang.Object) o5).$hashCode();
                case 8:
                    i4 = i4 ^ i5;
                    i3 = i3 + i4;
                    i0 = i0 + -1;
                    block = 1; continue;
                case 9:
                    return i3;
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
                    o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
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
        Object o0 = null, o1 = null;
        o0 = api.androidx.collection.MapCollections$MapIterator.$allocate();
        o1 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
        ((api.androidx.collection.MapCollections$MapIterator) o0).$init(o1);
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.collection.MapCollections$EntrySet) self).this$0;
        i0 = ((api.androidx.collection.MapCollections) o0).colGetSize();
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }
}
