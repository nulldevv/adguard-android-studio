package lowered.androidx.collection;

/** ArrayMap.java (androidx.collection.ArrayMap) */
public final class ArrayMap {
    /** Landroidx/collection/MapCollections; */
    public Object mCollections;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.collection.SimpleArrayMap) self).$init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.androidx.collection.SimpleArrayMap) self).$init(arg1);
        return;
    }

    /** <init>(Landroidx/collection/SimpleArrayMap;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.androidx.collection.SimpleArrayMap) self).$init(arg1);
        return;
    }

    /** getCollection()Landroidx/collection/MapCollections; */
    public static Object getCollection(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.collection.ArrayMap) self).mCollections;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.ArrayMap$1.$allocate();
                    ((api.androidx.collection.ArrayMap$1) o0).$init(self);
                    ((api.androidx.collection.ArrayMap) self).mCollections = o0;
                case 2:
                    o0 = ((api.androidx.collection.ArrayMap) self).mCollections;
                    return o0;
            }
        }
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.collection.MapCollections.containsAllHelper(self, arg1);
        return iA1;
    }

    /** entrySet()Ljava/util/Set; */
    public static Object entrySet(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap) self).getCollection();
        o0 = ((api.androidx.collection.MapCollections) o0).getEntrySet();
        return o0;
    }

    /** keySet()Ljava/util/Set; */
    public static Object keySet(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap) self).getCollection();
        o0 = ((api.androidx.collection.MapCollections) o0).getKeySet();
        return o0;
    }

    /** putAll(Ljava/util/Map;)V */
    public static void putAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.collection.SimpleArrayMap) self).mSize;
                    i1 = ((api.java.util.Map) arg1).size();
                    i0 = i0 + i1;
                    ((api.androidx.collection.SimpleArrayMap) self).ensureCapacity(i0);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    ((api.androidx.collection.SimpleArrayMap) self).put(o1, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.collection.MapCollections.removeAllHelper(self, arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.collection.MapCollections.retainAllHelper(self, arg1);
        return iA1;
    }

    /** values()Ljava/util/Collection; */
    public static Object values(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.collection.ArrayMap) self).getCollection();
        o0 = ((api.androidx.collection.MapCollections) o0).getValues();
        return o0;
    }
}
