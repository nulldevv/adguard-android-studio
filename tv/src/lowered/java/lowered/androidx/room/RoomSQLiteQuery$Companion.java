package lowered.androidx.room;

/** androidx.room.RoomSQLiteQuery$Companion */
public final class RoomSQLiteQuery$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.RoomSQLiteQuery$Companion) self).$init();
        return;
    }

    /** getDESIRED_POOL_SIZE$annotations()V */
    public static void getDESIRED_POOL_SIZE$annotations() throws Throwable {
        return;
    }

    /** getPOOL_LIMIT$annotations()V */
    public static void getPOOL_LIMIT$annotations() throws Throwable {
        return;
    }

    /** getQueryPool$annotations()V */
    public static void getQueryPool$annotations() throws Throwable {
        return;
    }

    /** acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery; */
    public static Object acquire(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "query";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.room.RoomSQLiteQuery.queryPool;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.lang.Integer.valueOf(arg2);
                        o1 = ((api.java.util.TreeMap) o0).ceilingEntry(o1);
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        ((api.java.util.TreeMap) o0).remove(o2);
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.androidx.room.RoomSQLiteQuery.class);
                        ((api.androidx.room.RoomSQLiteQuery) o1).init(arg1, arg2);
                        arg1 = "sqliteQuery";
                        api.kotlin.jvm.internal.p.e(o1, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    o0 = api.androidx.room.RoomSQLiteQuery.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.room.RoomSQLiteQuery) o0).$init(arg2, o1);
                    ((api.androidx.room.RoomSQLiteQuery) o0).init(arg1, arg2);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** copyFrom(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroidx/room/RoomSQLiteQuery; */
    public static Object copyFrom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "supportSQLiteQuery";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getSql();
        i1 = ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).getArgCount();
        o0 = ((api.androidx.room.RoomSQLiteQuery$Companion) self).acquire(o0, i1);
        o1 = api.androidx.room.RoomSQLiteQuery$Companion$copyFrom$1.$allocate();
        ((api.androidx.room.RoomSQLiteQuery$Companion$copyFrom$1) o1).$init(o0);
        ((api.androidx.sqlite.db.SupportSQLiteQuery) arg1).bindTo(o1);
        return o0;
    }

    /** prunePoolLocked$room_runtime_release()V */
    public static void prunePoolLocked$room_runtime_release(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.RoomSQLiteQuery.queryPool;
                    i1 = ((api.java.util.TreeMap) o0).size();
                    i2 = 15;
                    if (i1 <= i2) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.util.TreeMap) o0).size();
                    i1 = i1 + -10;
                    o0 = ((api.java.util.TreeMap) o0).descendingKeySet();
                    o0 = ((api.java.util.NavigableSet) o0).iterator();
                    o2 = "queryPool.descendingKeySet().iterator()";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                case 2:
                    i2 = i1 + -1;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) o0).next();
                    ((api.java.util.Iterator) o0).remove();
                    i1 = i2;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }
}
