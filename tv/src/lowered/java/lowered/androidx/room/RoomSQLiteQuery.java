package lowered.androidx.room;

/** RoomSQLiteQuery.kt (androidx.room.RoomSQLiteQuery) */
public final class RoomSQLiteQuery {
    public static final int BLOB = 5;
    /** Landroidx/room/RoomSQLiteQuery$Companion; */
    public static Object Companion;
    public static final int DESIRED_POOL_SIZE = 10;
    public static final int DOUBLE = 3;
    public static final int LONG = 2;
    public static final int NULL = 1;
    public static final int POOL_LIMIT = 15;
    public static final int STRING = 4;
    /** Ljava/util/TreeMap; */
    public static Object queryPool;
    public int argCount;
    /** [I */
    public int[] bindingTypes;
    /** [[B */
    public byte[][] blobBindings;
    public int capacity;
    /** [D */
    public double[] doubleBindings;
    /** [J */
    public long[] longBindings;
    public volatile String query;
    /** [Ljava/lang/String; */
    public String[] stringBindings;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.RoomSQLiteQuery$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.RoomSQLiteQuery$Companion) o0).$init(o1);
        api.androidx.room.RoomSQLiteQuery.Companion = o0;
        o0 = api.java.util.TreeMap.$allocate();
        ((api.java.util.TreeMap) o0).$init();
        api.androidx.room.RoomSQLiteQuery.queryPool = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int capacity) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.RoomSQLiteQuery) self).capacity = capacity;
        capacity = capacity + 1;
        o0 = new int[capacity];
        ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes = o0;
        o0 = new long[capacity];
        ((api.androidx.room.RoomSQLiteQuery) self).longBindings = o0;
        o0 = new double[capacity];
        ((api.androidx.room.RoomSQLiteQuery) self).doubleBindings = o0;
        o0 = new api.java.lang.String[capacity];
        ((api.androidx.room.RoomSQLiteQuery) self).stringBindings = o0;
        oA1 = new byte[capacity][];
        ((api.androidx.room.RoomSQLiteQuery) self).blobBindings = oA1;
        return;
    }

    /** <init>(ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.room.RoomSQLiteQuery) self).$init(arg1);
        return;
    }

    /** acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery; */
    public static Object acquire(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.RoomSQLiteQuery.Companion;
        arg1 = ((api.androidx.room.RoomSQLiteQuery$Companion) o0).acquire(arg1, arg2);
        return arg1;
    }

    /** copyFrom(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroidx/room/RoomSQLiteQuery; */
    public static Object copyFrom(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.RoomSQLiteQuery.Companion;
        arg1 = ((api.androidx.room.RoomSQLiteQuery$Companion) o0).copyFrom(arg1);
        return arg1;
    }

    /** getBindingTypes$annotations()V */
    public static void getBindingTypes$annotations() throws Throwable {
        return;
    }

    /** getBlobBindings$annotations()V */
    public static void getBlobBindings$annotations() throws Throwable {
        return;
    }

    /** getDoubleBindings$annotations()V */
    public static void getDoubleBindings$annotations() throws Throwable {
        return;
    }

    /** getLongBindings$annotations()V */
    public static void getLongBindings$annotations() throws Throwable {
        return;
    }

    /** getStringBindings$annotations()V */
    public static void getStringBindings$annotations() throws Throwable {
        return;
    }

    /** bindBlob(I[B)V */
    public static void bindBlob(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 5;
        ((int[]) o0)[index] = i1;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).blobBindings;
        ((Object[]) o0)[index] = value;
        return;
    }

    /** bindDouble(ID)V */
    public static void bindDouble(Object self, int index, double value) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(value);
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 3;
        ((int[]) o0)[index] = i1;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).doubleBindings;
        ((double[]) o0)[index] = Double.longBitsToDouble(bits2);
        return;
    }

    /** bindLong(IJ)V */
    public static void bindLong(Object self, int index, long value) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 2;
        ((int[]) o0)[index] = i1;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).longBindings;
        ((long[]) o0)[index] = value;
        return;
    }

    /** bindNull(I)V */
    public static void bindNull(Object self, int index) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 1;
        ((int[]) o0)[index] = i1;
        return;
    }

    /** bindString(ILjava/lang/String;)V */
    public static void bindString(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 4;
        ((int[]) o0)[index] = i1;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).stringBindings;
        ((Object[]) o0)[index] = value;
        return;
    }

    /** bindTo(Landroidx/sqlite/db/SupportSQLiteProgram;)V */
    public static void bindTo(Object self, Object statement) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "statement";
                    api.kotlin.jvm.internal.Intrinsics.f(statement, o0);
                    i0 = ((api.androidx.room.RoomSQLiteQuery) self).getArgCount();
                    i1 = 1;
                    if (i1 > i0) { block = 19; continue; }
                case 1:
                    i2 = i1;
                case 2:
                    o3 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
                    i3 = ((int[]) o3)[i2];
                    if (i3 == i1) { block = 16; continue; }
                case 3:
                    i4 = 2;
                    if (i3 == i4) { block = 15; continue; }
                case 4:
                    i4 = 3;
                    if (i3 == i4) { block = 14; continue; }
                case 5:
                    i4 = 4;
                    o5 = "Required value was null.";
                    if (i3 == i4) { block = 11; continue; }
                case 6:
                    i4 = 5;
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    o3 = ((api.androidx.room.RoomSQLiteQuery) self).blobBindings;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindBlob(i2, o3);
                    block = 17; continue;
                case 10:
                    statement = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o5).$toString();
                    ((api.java.lang.IllegalArgumentException) statement).$init(o0);
                    throw (Throwable) statement;
                case 11:
                    o3 = ((api.androidx.room.RoomSQLiteQuery) self).stringBindings;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindString(i2, o3);
                    block = 17; continue;
                case 13:
                    statement = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o5).$toString();
                    ((api.java.lang.IllegalArgumentException) statement).$init(o0);
                    throw (Throwable) statement;
                case 14:
                    o3 = ((api.androidx.room.RoomSQLiteQuery) self).doubleBindings;
                    l3 = Double.doubleToRawLongBits(((double[]) o3)[i2]);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindDouble(i2, Double.longBitsToDouble(l3));
                    block = 17; continue;
                case 15:
                    o3 = ((api.androidx.room.RoomSQLiteQuery) self).longBindings;
                    l3 = ((long[]) o3)[i2];
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindLong(i2, l3);
                    block = 17; continue;
                case 16:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) statement).bindNull(i2);
                case 17:
                    if (i2 == i0) { block = 19; continue; }
                case 18:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 19:
                    return;
            }
        }
    }

    /** clearBindings()V */
    public static void clearBindings(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i1 = 1;
        api.java.util.Arrays.fill$2(o0, i1);
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).stringBindings;
        i1 = 0;
        o1 = null;
        api.java.util.Arrays.fill(o0, o1);
        o0 = ((api.androidx.room.RoomSQLiteQuery) self).blobBindings;
        api.java.util.Arrays.fill(o0, o1);
        ((api.androidx.room.RoomSQLiteQuery) self).query = o1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** copyArgumentsFrom(Landroidx/room/RoomSQLiteQuery;)V */
    public static void copyArgumentsFrom(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        i0 = ((api.androidx.room.RoomSQLiteQuery) other).getArgCount();
        i0 = i0 + 1;
        o1 = ((api.androidx.room.RoomSQLiteQuery) other).bindingTypes;
        o2 = ((api.androidx.room.RoomSQLiteQuery) self).bindingTypes;
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
        o1 = ((api.androidx.room.RoomSQLiteQuery) other).longBindings;
        o2 = ((api.androidx.room.RoomSQLiteQuery) self).longBindings;
        api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
        o1 = ((api.androidx.room.RoomSQLiteQuery) other).stringBindings;
        o2 = ((api.androidx.room.RoomSQLiteQuery) self).stringBindings;
        api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
        o1 = ((api.androidx.room.RoomSQLiteQuery) other).blobBindings;
        o2 = ((api.androidx.room.RoomSQLiteQuery) self).blobBindings;
        api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
        other = ((api.androidx.room.RoomSQLiteQuery) other).doubleBindings;
        o1 = ((api.androidx.room.RoomSQLiteQuery) self).doubleBindings;
        api.java.lang.System.arraycopy(other, i3, o1, i3, i0);
        return;
    }

    /** getArgCount()I */
    public static int getArgCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.RoomSQLiteQuery) self).argCount;
        return i0;
    }

    /** getCapacity()I */
    public static int getCapacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.RoomSQLiteQuery) self).capacity;
        return i0;
    }

    /** getSql()Ljava/lang/String; */
    public static Object getSql(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomSQLiteQuery) self).query;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Required value was null.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** init(Ljava/lang/String;I)V */
    public static void init(Object self, Object query, int initArgCount) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        ((api.androidx.room.RoomSQLiteQuery) self).query = query;
        ((api.androidx.room.RoomSQLiteQuery) self).argCount = initArgCount;
        return;
    }

    /** release()V */
    public static void release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.RoomSQLiteQuery.queryPool;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.androidx.room.RoomSQLiteQuery) self).capacity;
                        o1 = api.java.lang.Integer.valueOf(i1);
                        ((api.java.util.Map) o0).put(o1, self);
                        o1 = api.androidx.room.RoomSQLiteQuery.Companion;
                        ((api.androidx.room.RoomSQLiteQuery$Companion) o1).prunePoolLocked();
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
