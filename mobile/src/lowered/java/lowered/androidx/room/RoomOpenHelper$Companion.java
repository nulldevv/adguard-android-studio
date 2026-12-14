package lowered.androidx.room;

/** androidx.room.RoomOpenHelper$Companion */
public final class RoomOpenHelper$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.RoomOpenHelper$Companion) self).$init();
        return;
    }

    /** hasEmptySchema$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)Z */
    public static int hasEmptySchema$room_runtime_release(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'";
                    arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query$2(o0);
                case 1:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).moveToFirst();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).getInt(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    api.q7.c.a(arg1, o0);
                    return i1;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** hasRoomMasterTable$room_runtime_release(Landroidx/sqlite/db/SupportSQLiteDatabase;)Z */
    public static int hasRoomMasterTable$room_runtime_release(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name=\'room_master_table\'";
                    arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query$2(o0);
                case 1:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).moveToFirst();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).getInt(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i1 = 1;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    api.q7.c.a(arg1, o0);
                    return i1;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
