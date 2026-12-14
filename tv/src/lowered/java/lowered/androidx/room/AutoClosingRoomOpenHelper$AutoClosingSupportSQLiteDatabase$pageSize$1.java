package lowered.androidx.room;

/** androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1 */
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1 {
    /** Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1) o0).$init();
        api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "getPageSize()J";
        i1 = 0;
        o1 = null;
        o2 = api.androidx.sqlite.db.SupportSQLiteDatabase.class;
        o3 = "pageSize";
        ((api.kotlin.jvm.internal.v) self).$init(o2, o3, o0, i1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        l0 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).getPageSize();
        arg1 = api.java.lang.Long.valueOf(l0);
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        l0 = ((api.java.lang.Number) arg2).longValue();
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).setPageSize(l0);
        return;
    }
}
