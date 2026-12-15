package lowered.androidx.room;

/** AutoClosingRoomOpenHelper.kt (androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) */
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement {
    /** Landroidx/room/AutoCloser; */
    public Object autoCloser;
    /** Ljava/util/ArrayList; */
    public Object binds;
    public String sql;

    /** <init>(Ljava/lang/String;Landroidx/room/AutoCloser;)V */
    public static void initialize(Object self, Object sql, Object autoCloser) throws Throwable {
        Object o0 = null;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = "autoCloser";
        api.kotlin.jvm.internal.Intrinsics.g(autoCloser, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).sql = sql;
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).autoCloser = autoCloser;
        sql = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) sql).$init();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds = sql;
        return;
    }

    /** access$doBinds(Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement;Landroidx/sqlite/db/SupportSQLiteStatement;)V */
    public static void access$doBinds(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) arg1).doBinds(arg2);
        return;
    }

    /** access$getSql$p(Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement;)Ljava/lang/String; */
    public static Object access$getSql$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) arg1).sql;
        return arg1;
    }

    /** doBinds(Landroidx/sqlite/db/SupportSQLiteStatement;)V */
    public static void doBinds(Object self, Object supportSQLiteStatement) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 2:
                    ((api.java.util.Iterator) o0).next();
                    i2 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o3 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    o1 = ((api.java.util.ArrayList) o3).get(i1);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) supportSQLiteStatement).bindNull(i2);
                    block = 14; continue;
                case 6:
                    i3 = (o1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o1).longValue();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) supportSQLiteStatement).bindLong(i2, l3);
                    block = 14; continue;
                case 8:
                    i3 = (o1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l3 = Double.doubleToRawLongBits(((api.java.lang.Number) o1).doubleValue());
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) supportSQLiteStatement).bindDouble(i2, Double.longBitsToDouble(l3));
                    block = 14; continue;
                case 10:
                    i3 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) supportSQLiteStatement).bindString(i2, o1);
                    block = 14; continue;
                case 12:
                    i3 = (o1 instanceof byte[] ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) supportSQLiteStatement).bindBlob(i2, o1);
                case 14:
                    i1 = i2;
                    block = 1; continue;
                case 15:
                    return;
            }
        }
    }

    /** executeSqliteStatementWithRefCount(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object executeSqliteStatementWithRefCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).autoCloser;
        o1 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1) o1).$init(self, arg1);
        arg1 = ((api.androidx.room.AutoCloser) o0).executeRefCountingFunction(o1);
        return arg1;
    }

    /** saveBinds(ILjava/lang/Object;)V */
    public static void saveBinds(Object self, int bindIndex, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bindIndex = bindIndex + -1;
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (bindIndex < i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 > bindIndex) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.ArrayList) o1).add(o2);
                    if (i0 == bindIndex) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
                    ((api.java.util.ArrayList) o0).set(bindIndex, value);
                    return;
            }
        }
    }

    /** bindBlob(I[B)V */
    public static void bindBlob(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).saveBinds(index, value);
        return;
    }

    /** bindDouble(ID)V */
    public static void bindDouble(Object self, int index, double value) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(value);
        Object oA2 = null;
        oA2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits2));
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).saveBinds(index, oA2);
        return;
    }

    /** bindLong(IJ)V */
    public static void bindLong(Object self, int index, long value) throws Throwable {
        Object oA2 = null;
        oA2 = api.java.lang.Long.valueOf(value);
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).saveBinds(index, oA2);
        return;
    }

    /** bindNull(I)V */
    public static void bindNull(Object self, int index) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).saveBinds(index, o0);
        return;
    }

    /** bindString(ILjava/lang/String;)V */
    public static void bindString(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).saveBinds(index, value);
        return;
    }

    /** clearBindings()V */
    public static void clearBindings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).binds;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** execute()V */
    public static void execute(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1.INSTANCE;
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).executeSqliteStatementWithRefCount(o0);
        return;
    }

    /** executeInsert()J */
    public static long executeInsert(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeInsert$1.INSTANCE;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).executeSqliteStatementWithRefCount(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** executeUpdateDelete()I */
    public static int executeUpdateDelete(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1.INSTANCE;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).executeSqliteStatementWithRefCount(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        i0 = ((api.java.lang.Number) o0).intValue();
        return i0;
    }

    /** simpleQueryForLong()J */
    public static long simpleQueryForLong(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1.INSTANCE;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).executeSqliteStatementWithRefCount(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) o0).longValue();
        return l0;
    }

    /** simpleQueryForString()Ljava/lang/String; */
    public static Object simpleQueryForString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1.INSTANCE;
        o0 = ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement) self).executeSqliteStatementWithRefCount(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }
}
