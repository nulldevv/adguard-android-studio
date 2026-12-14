package lowered.androidx.collection;

/** androidx.collection.ArraySet$1 */
public final class ArraySet$1 {
    /** Landroidx/collection/ArraySet; */
    public Object this$0;

    /** <init>(Landroidx/collection/ArraySet;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.ArraySet$1) self).this$0 = arg1;
        ((api.androidx.collection.MapCollections) self).$init();
        return;
    }

    /** colClear()V */
    public static void colClear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArraySet$1) self).this$0;
        ((api.androidx.collection.ArraySet) o0).clear();
        return;
    }

    /** colGetEntry(II)Ljava/lang/Object; */
    public static Object colGetEntry(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA2 = ((api.androidx.collection.ArraySet$1) self).this$0;
        oA2 = ((api.androidx.collection.ArraySet) oA2).mArray;
        oA1 = ((Object[]) oA2)[arg1];
        return oA1;
    }

    /** colGetMap()Ljava/util/Map; */
    public static Object colGetMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "not a map";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** colGetSize()I */
    public static int colGetSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.collection.ArraySet$1) self).this$0;
        i0 = ((api.androidx.collection.ArraySet) o0).mSize;
        return i0;
    }

    /** colIndexOfKey(Ljava/lang/Object;)I */
    public static int colIndexOfKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.ArraySet$1) self).this$0;
        iA1 = ((api.androidx.collection.ArraySet) o0).indexOf(arg1);
        return iA1;
    }

    /** colIndexOfValue(Ljava/lang/Object;)I */
    public static int colIndexOfValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.ArraySet$1) self).this$0;
        iA1 = ((api.androidx.collection.ArraySet) o0).indexOf(arg1);
        return iA1;
    }

    /** colPut(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void colPut(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.collection.ArraySet$1) self).this$0;
        ((api.androidx.collection.ArraySet) arg2).add(arg1);
        return;
    }

    /** colRemoveAt(I)V */
    public static void colRemoveAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArraySet$1) self).this$0;
        ((api.androidx.collection.ArraySet) o0).removeAt(arg1);
        return;
    }

    /** colSetValue(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object colSetValue(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "not a map";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(arg2);
        throw (Throwable) oA1;
    }
}
