package lowered.P;

/** InMemoryPreferencesAdapter.kt (P.a) */
public final class InMemoryPreferencesAdapter {
    /** Ljava/util/HashMap; */
    public Object map;
    /** Lkotlin/jvm/functions/Function1; */
    public Object storageChangedBlock;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.P.InMemoryPreferencesAdapter) self).map = o0;
        o0 = api.P.InMemoryPreferencesAdapter$a.e;
        ((api.P.InMemoryPreferencesAdapter) self).storageChangedBlock = o0;
        return;
    }

    /** a(Le4/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    key = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.java.util.HashMap) o0).get(key);
                    i0 = 0;
                    o0 = null;
                    if (key != null) { block = 2; continue; }
                case 1:
                    block = 54; continue;
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(key);
                    i1 = (key instanceof api.java.util.Set ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o2 = o0;
                    block = 5; continue;
                case 4:
                    o2 = key;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.java.util.Set.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o0 = o2;
                    block = 54; continue;
                case 7:
                    o2 = api.java.util.Set.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o2);
                    o4 = api.java.lang.String.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 11; continue; }
                case 8:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 11:
                    o4 = api.java.lang.Integer.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 16; continue; }
                case 12:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) key).intValue();
                    key = api.java.lang.Integer.valueOf(iA1);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 14:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 15:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.m(key);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 16:
                    o4 = api.java.lang.Long.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 21; continue; }
                case 17:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) key).longValue();
                    key = api.java.lang.Long.valueOf(l0);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 19:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 20:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.o(key);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 21:
                    o4 = api.java.lang.Float.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 26; continue; }
                case 22:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) key).floatValue());
                    key = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 24:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 25:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.k(key);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 26:
                    o4 = api.java.lang.Double.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 31; continue; }
                case 27:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) key).doubleValue());
                    key = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 29:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 30:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.j(key);
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 31:
                    o4 = api.java.lang.Boolean.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 == 0) { block = 39; continue; }
                case 32:
                    i1 = (key instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 34:
                    i1 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 54; continue; }
                case 35:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o1 = api.java.util.Locale.ROOT;
                    key = ((api.java.lang.String) key).toLowerCase(o1);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o1);
                    o1 = "true";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(key, o1);
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    key = api.java.lang.Boolean.TRUE;
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 37:
                    o1 = "false";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(key, o1);
                    if (iA1 == 0) { block = 54; continue; }
                case 38:
                    key = api.java.lang.Boolean.FALSE;
                    o0 = key;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    block = 54; continue;
                case 39:
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o3, o2);
                    if (i2 == 0) { block = 54; continue; }
                case 40:
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    key = bridge.Runtime.cast(key, api.java.util.Set.class);
                    block = 45; continue;
                case 42:
                    i1 = (key instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 44; continue; }
                case 43:
                    key = bridge.Runtime.cast(key, api.java.lang.Iterable.class);
                    key = api.f7.q.d1(key);
                    block = 45; continue;
                case 44:
                    key = o0;
                case 45:
                    if (key == null) { block = 54; continue; }
                case 46:
                    i1 = ((api.java.util.Collection) key).isEmpty();
                    i2 = 1;
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    block = 52; continue;
                case 48:
                    o1 = ((api.java.lang.Iterable) key).iterator();
                case 49:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 52; continue; }
                case 50:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 49; continue; }
                case 51:
                    i2 = 0;
                    o2 = null;
                case 52:
                    if (i2 == 0) { block = 54; continue; }
                case 53:
                    o0 = key;
                case 54:
                    if (o0 != null) { block = 56; continue; }
                case 55:
                    block = 57; continue;
                case 56:
                    defaultValue = o0;
                case 57:
                    return defaultValue;
            }
        }
    }

    /** b(Le4/c;Ljava/lang/Long;)V */
    public static void b(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }

    /** c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object key, Object defaultValue, Object deserializer) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = "deserializer";
                    api.kotlin.jvm.internal.Intrinsics.g(deserializer, o0);
                    i0 = 0;
                    o0 = null;
                    key = ((api.P.InMemoryPreferencesAdapter) self).n(key, o0);
                    if (key != null) { block = 2; continue; }
                case 1:
                    return defaultValue;
                case 2:
                    key = ((api.kotlin.jvm.functions.Function1) deserializer).invoke(key);
                    if (key != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    defaultValue = key;
                case 5:
                    return defaultValue;
            }
        }
    }

    /** d(Le4/c;Lx5/e;)V */
    public static void d(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    iA2 = ((api.x5.Countable) value).getCode();
                    value = api.java.lang.Integer.valueOf(iA2);
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object getStorageChangedBlock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.InMemoryPreferencesAdapter) self).storageChangedBlock;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o1 = "<get-keys>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.e4.StorageKeyImpl.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.e4.StorageKeyImpl) o3).$init(o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    o1 = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    key = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.java.util.HashMap) o0).get(key);
                    if (key != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(key);
                    i0 = (key instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = o2;
                    block = 9; continue;
                case 8:
                    o0 = key;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = o0;
                    block = 58; continue;
                case 11:
                    o0 = api.java.lang.Long.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.java.lang.String.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 15:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) key).intValue();
                    key = api.java.lang.Integer.valueOf(iA1);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 18:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.m(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 20:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 25; continue; }
                case 21:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) key).longValue();
                    o2 = api.java.lang.Long.valueOf(l0);
                    block = 58; continue;
                case 23:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o2 = api.N8.o.o(key);
                    block = 58; continue;
                case 25:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 30; continue; }
                case 26:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) key).floatValue());
                    key = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 28:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.k(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 30:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) key).doubleValue());
                    key = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 33:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.j(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 35:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 43; continue; }
                case 36:
                    i0 = (key instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 38:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    key = ((api.java.lang.String) key).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    key = api.java.lang.Boolean.TRUE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    key = api.java.lang.Boolean.FALSE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                    block = 58; continue;
                case 43:
                    o1 = api.java.util.Set.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (key instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    key = bridge.Runtime.cast(key, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (key instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    key = bridge.Runtime.cast(key, api.java.lang.Iterable.class);
                    key = api.f7.q.d1(key);
                    block = 49; continue;
                case 48:
                    key = o2;
                case 49:
                    if (key == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) key).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) key).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Long.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    defaultValue = o2;
                    block = 62; continue;
                case 61:
                    defaultValue = o0;
                case 62:
                    return defaultValue;
            }
        }
    }

    /** h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object h(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    o1 = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    key = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.java.util.HashMap) o0).get(key);
                    if (key != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(key);
                    i0 = (key instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = o2;
                    block = 9; continue;
                case 8:
                    o0 = key;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = o0;
                    block = 58; continue;
                case 11:
                    o0 = api.java.lang.Integer.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.java.lang.String.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 15:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) key).intValue();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                    block = 58; continue;
                case 18:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o2 = api.N8.o.m(key);
                    block = 58; continue;
                case 20:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 25; continue; }
                case 21:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) key).longValue();
                    key = api.java.lang.Long.valueOf(l0);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 23:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.o(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 25:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 30; continue; }
                case 26:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) key).floatValue());
                    key = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 28:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.k(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 30:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 35; continue; }
                case 31:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) key).doubleValue());
                    key = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 33:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.j(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 35:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 43; continue; }
                case 36:
                    i0 = (key instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 38:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    key = ((api.java.lang.String) key).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    key = api.java.lang.Boolean.TRUE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    key = api.java.lang.Boolean.FALSE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    block = 58; continue;
                case 43:
                    o1 = api.java.util.Set.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (key instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    key = bridge.Runtime.cast(key, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (key instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    key = bridge.Runtime.cast(key, api.java.lang.Iterable.class);
                    key = api.f7.q.d1(key);
                    block = 49; continue;
                case 48:
                    key = o2;
                case 49:
                    if (key == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) key).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) key).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    defaultValue = o2;
                    block = 62; continue;
                case 61:
                    defaultValue = o0;
                case 62:
                    return defaultValue;
            }
        }
    }

    /** i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object key, Object value, Object serializer) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = "serializer";
                    api.kotlin.jvm.internal.Intrinsics.g(serializer, o0);
                    if (value == null) { block = 3; continue; }
                case 1:
                    value = ((api.kotlin.jvm.functions.Function1) serializer).invoke(value);
                    value = bridge.Runtime.cast(value, api.java.lang.String.class);
                    if (value == null) { block = 3; continue; }
                case 2:
                    serializer = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) serializer).put(key, value);
                    return;
                case 3:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                    return;
            }
        }
    }

    /** j(Le4/c;Ljava/lang/String;)V */
    public static void j(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }

    /** k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.b(self, arg1, arg2);
        return arg1;
    }

    /** l(Le4/c;)Z */
    public static int l(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
        key = ((api.e4.StorageKey) key).getValue();
        iA1 = ((api.java.util.HashMap) o0).containsKey(key);
        return iA1;
    }

    /** m(Le4/c;Ljava/lang/Boolean;)V */
    public static void m(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }

    /** n(Le4/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    o1 = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 60; continue; }
                case 4:
                    key = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.java.util.HashMap) o0).get(key);
                    if (key != null) { block = 6; continue; }
                case 5:
                    block = 57; continue;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(key);
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = o2;
                    block = 9; continue;
                case 8:
                    o1 = key;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = o1;
                    block = 57; continue;
                case 11:
                    o1 = api.java.lang.String.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    if (i0 == 0) { block = 57; continue; }
                case 13:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 14:
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 19; continue; }
                case 15:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) key).intValue();
                    key = api.java.lang.Integer.valueOf(iA1);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 17:
                    if (i0 == 0) { block = 57; continue; }
                case 18:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.m(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 19:
                    o1 = api.java.lang.Long.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 24; continue; }
                case 20:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) key).longValue();
                    key = api.java.lang.Long.valueOf(l0);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 22:
                    if (i0 == 0) { block = 57; continue; }
                case 23:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.o(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 24:
                    o1 = api.java.lang.Float.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 29; continue; }
                case 25:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) key).floatValue());
                    key = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 27:
                    if (i0 == 0) { block = 57; continue; }
                case 28:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.k(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 29:
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 34; continue; }
                case 30:
                    i1 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) key).doubleValue());
                    key = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 32:
                    if (i0 == 0) { block = 57; continue; }
                case 33:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.j(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 34:
                    o1 = api.java.lang.Boolean.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i1 == 0) { block = 42; continue; }
                case 35:
                    i1 = (key instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 37:
                    if (i0 == 0) { block = 57; continue; }
                case 38:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    key = ((api.java.lang.String) key).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    key = api.java.lang.Boolean.TRUE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 40:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (iA1 == 0) { block = 57; continue; }
                case 41:
                    key = api.java.lang.Boolean.FALSE;
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 57; continue;
                case 42:
                    o0 = api.java.util.Set.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o3, o0);
                    if (i0 == 0) { block = 57; continue; }
                case 43:
                    i0 = (key instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 45; continue; }
                case 44:
                    key = bridge.Runtime.cast(key, api.java.util.Set.class);
                    block = 48; continue;
                case 45:
                    i0 = (key instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 47; continue; }
                case 46:
                    key = bridge.Runtime.cast(key, api.java.lang.Iterable.class);
                    key = api.f7.q.d1(key);
                    block = 48; continue;
                case 47:
                    key = o2;
                case 48:
                    if (key == null) { block = 57; continue; }
                case 49:
                    i0 = ((api.java.util.Collection) key).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 51; continue; }
                case 50:
                    block = 55; continue;
                case 51:
                    o0 = ((api.java.lang.Iterable) key).iterator();
                case 52:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 55; continue; }
                case 53:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 52; continue; }
                case 54:
                    i1 = 0;
                    o1 = null;
                case 55:
                    if (i1 == 0) { block = 57; continue; }
                case 56:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 57:
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    block = 61; continue;
                case 59:
                    defaultValue = o2;
                    block = 61; continue;
                case 60:
                    defaultValue = o0;
                case 61:
                    return defaultValue;
            }
        }
    }

    /** o(Le4/c;Ljava/util/Set;)V */
    public static void o(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }

    /** p(Le4/c;Lx5/e$a;)Lx5/e; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.a(self, arg1, arg2);
        return arg1;
    }

    /** q(Le4/c;Lx5/e$a;)Le4/a; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.c(self, arg1, arg2);
        return arg1;
    }

    /** r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e; */
    public static Object r(Object self, Object key, Object defaultValue, Object converter) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = "converter";
                    api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
                    i0 = 0;
                    o0 = null;
                    key = ((api.P.InMemoryPreferencesAdapter) self).h(key, o0);
                    if (key == null) { block = 4; continue; }
                case 1:
                    key = ((api.kotlin.jvm.functions.Function1) converter).invoke(key);
                    key = bridge.Runtime.cast(key, api.x5.Countable.class);
                    if (key != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    defaultValue = key;
                case 4:
                    return defaultValue;
            }
        }
    }

    /** s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object s(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    o1 = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    i1 = (o0 instanceof api.java.lang.Boolean ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 61; continue; }
                case 4:
                    key = ((api.e4.StorageKey) key).getValue();
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.java.util.HashMap) o0).get(key);
                    if (key != null) { block = 6; continue; }
                case 5:
                    block = 58; continue;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(key);
                    i0 = (key instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = o2;
                    block = 9; continue;
                case 8:
                    o1 = key;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = o1;
                    block = 58; continue;
                case 11:
                    o1 = api.java.lang.Boolean.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o3 = api.java.lang.String.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 15; continue; }
                case 12:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 15:
                    o3 = api.java.lang.Integer.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 20; continue; }
                case 16:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) key).intValue();
                    key = api.java.lang.Integer.valueOf(iA1);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 18:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 19:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.m(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 20:
                    o3 = api.java.lang.Long.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 25; continue; }
                case 21:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) key).longValue();
                    key = api.java.lang.Long.valueOf(l0);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 23:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 24:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.o(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 25:
                    o3 = api.java.lang.Float.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 30; continue; }
                case 26:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) key).floatValue());
                    key = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 28:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 29:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.k(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 30:
                    o3 = api.java.lang.Double.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 35; continue; }
                case 31:
                    i0 = (key instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    key = bridge.Runtime.cast(key, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) key).doubleValue());
                    key = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 33:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 34:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    key = api.N8.o.j(key);
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 35:
                    o3 = api.java.lang.Boolean.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i3 == 0) { block = 43; continue; }
                case 36:
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    block = 58; continue;
                case 38:
                    i0 = (key instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 58; continue; }
                case 39:
                    key = bridge.Runtime.cast(key, api.java.lang.String.class);
                    o0 = api.java.util.Locale.ROOT;
                    key = ((api.java.lang.String) key).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(key, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o2 = api.java.lang.Boolean.TRUE;
                    block = 58; continue;
                case 41:
                    o0 = "false";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(key, o0);
                    if (iA1 == 0) { block = 58; continue; }
                case 42:
                    o2 = api.java.lang.Boolean.FALSE;
                    block = 58; continue;
                case 43:
                    o0 = api.java.util.Set.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i0 == 0) { block = 58; continue; }
                case 44:
                    i0 = (key instanceof api.java.util.Set ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    key = bridge.Runtime.cast(key, api.java.util.Set.class);
                    block = 49; continue;
                case 46:
                    i0 = (key instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    key = bridge.Runtime.cast(key, api.java.lang.Iterable.class);
                    key = api.f7.q.d1(key);
                    block = 49; continue;
                case 48:
                    key = o2;
                case 49:
                    if (key == null) { block = 58; continue; }
                case 50:
                    i0 = ((api.java.util.Collection) key).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    o0 = ((api.java.lang.Iterable) key).iterator();
                case 53:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 56; continue; }
                case 54:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i3 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                case 56:
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    o2 = key;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 62; continue;
                case 60:
                    defaultValue = o2;
                    block = 62; continue;
                case 61:
                    defaultValue = o0;
                case 62:
                    return defaultValue;
            }
        }
    }

    /** t(Le4/c;Ljava/lang/Integer;)V */
    public static void t(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.Map) o0).put(key, value);
                    block = 3; continue;
                case 2:
                    value = ((api.P.InMemoryPreferencesAdapter) self).map;
                    key = ((api.e4.StorageKey) key).getValue();
                    ((api.java.util.HashMap) value).remove(key);
                case 3:
                    return;
            }
        }
    }
}
