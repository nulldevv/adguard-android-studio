package lowered.androidx.room;

/** androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 */
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 {
    /** Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1.$allocate();
        ((api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1) o0).$init();
        api.androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "getVersion()I";
        i1 = 0;
        o1 = null;
        o2 = api.androidx.sqlite.db.SupportSQLiteDatabase.class;
        o3 = "version";
        ((api.kotlin.jvm.internal.v) self).$init(o2, o3, o0, i1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        iA1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).getVersion();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.sqlite.db.SupportSQLiteDatabase.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA2 = ((api.java.lang.Number) arg2).intValue();
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).setVersion(iA2);
        return;
    }
}
