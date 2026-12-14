package lowered.androidx.collection;

/** androidx.collection.ArrayMap$1 */
public final class ArrayMap$1 {
    /** Landroidx/collection/ArrayMap; */
    public Object this$0;

    /** <init>(Landroidx/collection/ArrayMap;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.ArrayMap$1) self).this$0 = arg1;
        ((api.androidx.collection.MapCollections) self).$init();
        return;
    }

    /** colClear()V */
    public static void colClear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        ((api.androidx.collection.SimpleArrayMap) o0).clear();
        return;
    }

    /** colGetEntry(II)Ljava/lang/Object; */
    public static Object colGetEntry(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        o0 = ((api.androidx.collection.SimpleArrayMap) o0).mArray;
        arg1 = arg1 << 1;
        arg1 = arg1 + arg2;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** colGetMap()Ljava/util/Map; */
    public static Object colGetMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        return o0;
    }

    /** colGetSize()I */
    public static int colGetSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        i0 = ((api.androidx.collection.SimpleArrayMap) o0).mSize;
        return i0;
    }

    /** colIndexOfKey(Ljava/lang/Object;)I */
    public static int colIndexOfKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        iA1 = ((api.androidx.collection.SimpleArrayMap) o0).indexOfKey(arg1);
        return iA1;
    }

    /** colIndexOfValue(Ljava/lang/Object;)I */
    public static int colIndexOfValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        iA1 = ((api.androidx.collection.SimpleArrayMap) o0).indexOfValue(arg1);
        return iA1;
    }

    /** colPut(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void colPut(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg2);
        return;
    }

    /** colRemoveAt(I)V */
    public static void colRemoveAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        ((api.androidx.collection.SimpleArrayMap) o0).removeAt(arg1);
        return;
    }

    /** colSetValue(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object colSetValue(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.collection.ArrayMap$1) self).this$0;
        oA1 = ((api.androidx.collection.SimpleArrayMap) o0).setValueAt(arg1, arg2);
        return oA1;
    }
}
