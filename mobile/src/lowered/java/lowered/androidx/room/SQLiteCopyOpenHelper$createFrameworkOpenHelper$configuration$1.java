package lowered.androidx.room;

/** androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1 */
public final class SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1 {
    public int $version;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1) self).$version = arg1;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).$init(arg2);
        return;
    }

    /** onCreate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        return;
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1) self).$version;
                    i1 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).setVersion(i0);
                case 2:
                    return;
            }
        }
    }

    /** onUpgrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onUpgrade(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        oA2 = "db";
        api.kotlin.jvm.internal.p.g(arg1, oA2);
        return;
    }
}
