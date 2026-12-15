package lowered.androidx.collection;

/** MapCollections.java (androidx.collection.MapCollections) */
public abstract class MapCollections {
    /** Landroidx/collection/MapCollections$EntrySet; */
    public Object mEntrySet;
    /** Landroidx/collection/MapCollections$KeySet; */
    public Object mKeySet;
    /** Landroidx/collection/MapCollections$ValuesCollection; */
    public Object mValues;

    /** colClear()V */
    public abstract void colClear();

    /** colGetEntry(II)Ljava/lang/Object; */
    public abstract Object colGetEntry(int arg1, int arg2);

    /** colGetMap()Ljava/util/Map; */
    public abstract Object colGetMap();

    /** colGetSize()I */
    public abstract int colGetSize();

    /** colIndexOfKey(Ljava/lang/Object;)I */
    public abstract int colIndexOfKey(Object arg1);

    /** colIndexOfValue(Ljava/lang/Object;)I */
    public abstract int colIndexOfValue(Object arg1);

    /** colPut(Ljava/lang/Object;Ljava/lang/Object;)V */
    public abstract void colPut(Object arg1, Object arg2);

    /** colRemoveAt(I)V */
    public abstract void colRemoveAt(int arg1);

    /** colSetValue(ILjava/lang/Object;)Ljava/lang/Object; */
    public abstract Object colSetValue(int arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** containsAllHelper(Ljava/util/Map;Ljava/util/Collection;)Z */
    public static int containsAllHelper(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i0 = ((api.java.util.Map) arg1).containsKey(o0);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** equalsSetHelper(Ljava/util/Set;Ljava/lang/Object;)Z */
    public static int equalsSetHelper(Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg2 instanceof api.java.util.Set ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Set.class);
                case 4:
                    try {
                        i1 = ((api.java.util.Set) arg1).size();
                        i3 = ((api.java.util.Set) arg2).size();
                        if (i1 != i3) { block = 8; continue; }
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        iA0 = ((api.java.util.Set) arg1).containsAll(arg2);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    return i0;
                case 10:
                    return i2;
            }
        }
    }

    /** removeAllHelper(Ljava/util/Map;Ljava/util/Collection;)Z */
    public static int removeAllHelper(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).size();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    ((api.java.util.Map) arg1).remove(o1);
                    block = 1; continue;
                case 3:
                    iA0 = ((api.java.util.Map) arg1).size();
                    if (i0 == iA0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** retainAllHelper(Ljava/util/Map;Ljava/util/Collection;)Z */
    public static int retainAllHelper(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).size();
                    o1 = ((api.java.util.Map) arg1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) arg2).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Iterator) o1).remove();
                    block = 1; continue;
                case 4:
                    iA0 = ((api.java.util.Map) arg1).size();
                    if (i0 == iA0) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return iA0;
            }
        }
    }

    /** getEntrySet()Ljava/util/Set; */
    public static Object getEntrySet(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections) self).mEntrySet;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.MapCollections$EntrySet.$allocate();
                    ((api.androidx.collection.MapCollections$EntrySet) o0).$init(self);
                    ((api.androidx.collection.MapCollections) self).mEntrySet = o0;
                case 2:
                    o0 = ((api.androidx.collection.MapCollections) self).mEntrySet;
                    return o0;
            }
        }
    }

    /** getKeySet()Ljava/util/Set; */
    public static Object getKeySet(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections) self).mKeySet;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.MapCollections$KeySet.$allocate();
                    ((api.androidx.collection.MapCollections$KeySet) o0).$init(self);
                    ((api.androidx.collection.MapCollections) self).mKeySet = o0;
                case 2:
                    o0 = ((api.androidx.collection.MapCollections) self).mKeySet;
                    return o0;
            }
        }
    }

    /** getValues()Ljava/util/Collection; */
    public static Object getValues(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.MapCollections) self).mValues;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.MapCollections$ValuesCollection.$allocate();
                    ((api.androidx.collection.MapCollections$ValuesCollection) o0).$init(self);
                    ((api.androidx.collection.MapCollections) self).mValues = o0;
                case 2:
                    o0 = ((api.androidx.collection.MapCollections) self).mValues;
                    return o0;
            }
        }
    }

    /** toArrayHelper(I)[Ljava/lang/Object; */
    public static Object toArrayHelper(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.MapCollections) self).colGetSize();
                    o1 = new api.java.lang.Object[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.collection.MapCollections) self).colGetEntry(i2, arg1);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** toArrayHelper([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object toArrayHelper$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.MapCollections) self).colGetSize();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.collection.MapCollections) self).colGetEntry(i1, arg2);
                    ((Object[]) arg1)[i1] = o2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 <= i0) { block = 7; continue; }
                case 6:
                    arg2 = 0;
                    oA2 = null;
                    ((Object[]) arg1)[i0] = oA2;
                case 7:
                    return arg1;
            }
        }
    }
}
