package lowered.androidx.room.util;

/** androidx.room.util.ViewInfo$Companion */
public final class ViewInfo$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.util.ViewInfo$Companion) self).$init();
        return;
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/ViewInfo; */
    public static Object read(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "database";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "viewName";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT name, sql FROM sqlite_master WHERE type = \'view\' AND name = \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    i1 = 39;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query$2(o0);
                case 1:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).moveToFirst();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = api.androidx.room.util.ViewInfo.$allocate();
                        i0 = 0;
                        o0 = null;
                        o0 = ((api.android.database.Cursor) arg1).getString(i0);
                        o2 = "cursor.getString(0)";
                        api.kotlin.jvm.internal.p.e(o0, o2);
                        i2 = 1;
                        o2 = ((api.android.database.Cursor) arg1).getString(i2);
                        ((api.androidx.room.util.ViewInfo) arg2).$init(o0, o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg2 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.room.util.ViewInfo.$allocate();
                        ((api.androidx.room.util.ViewInfo) o0).$init(arg2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    arg2 = o0;
                case 6:
                    api.y6.c.a(arg1, o1);
                    return arg2;
                case 7:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o0 = caughtError;
                    api.y6.c.a(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }
}
