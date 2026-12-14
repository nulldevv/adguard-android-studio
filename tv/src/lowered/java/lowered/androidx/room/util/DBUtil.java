package lowered.androidx.room.util;

/** androidx.room.util.DBUtil */
public final class DBUtil {

    /** createCancellationSignal()Landroid/os/CancellationSignal; */
    public static Object createCancellationSignal() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.createCancellationSignal();
        return o0;
    }

    /** dropFtsSyncTriggers(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void dropFtsSyncTriggers(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.n6.q.c();
                    o1 = "SELECT name FROM sqlite_master WHERE type = \'trigger\'";
                    o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query$2(o1);
                case 1:
                    try {
                        i2 = ((api.android.database.Cursor) o1).moveToNext();
                        i3 = 0;
                        o3 = null;
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.android.database.Cursor) o1).getString(i3);
                        ((api.java.util.List) o0).add(o2);
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    i2 = 0;
                    o2 = null;
                    api.y6.c.a(o1, o2);
                    o0 = api.n6.q.a(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o4 = "triggerName";
                    api.kotlin.jvm.internal.p.e(o1, o4);
                    o4 = "room_fts_content_sync_";
                    i5 = 2;
                    i4 = api.V7.o.K(o1, o4, i3, i5, o2);
                    if (i4 == 0) { block = 6; continue; }
                case 8:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "DROP TRIGGER IF EXISTS ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o1);
                    block = 6; continue;
                case 9:
                    return;
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o0 = caughtError;
                    api.y6.c.a(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** foreignKeyCheck(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)V */
    public static void foreignKeyCheck(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "tableName";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "PRAGMA foreign_key_check(`";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "`)";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query$2(arg2);
                case 1:
                    try {
                        iA1 = ((api.android.database.Cursor) arg1).getCount();
                        if (iA1 > 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA1 = 0;
                    arg2 = null;
                    api.y6.c.a(arg1, arg2);
                    return;
                case 4:
                    arg2 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        arg2 = api.androidx.room.util.DBUtil.processForeignKeyCheckFailure(arg1);
                        o0 = api.android.database.sqlite.SQLiteConstraintException.$allocate();
                        ((api.android.database.sqlite.SQLiteConstraintException) o0).$init(arg2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o0 = caughtError;
                    api.y6.c.a(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }

    /** processForeignKeyCheckFailure(Landroid/database/Cursor;)Ljava/lang/String; */
    public static Object processForeignKeyCheckFailure(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.android.database.Cursor) arg1).getCount();
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                case 1:
                    i3 = ((api.android.database.Cursor) arg1).moveToNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    i3 = ((api.android.database.Cursor) arg1).isFirst();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = "Foreign key violation(s) detected in \'";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = 0;
                    o3 = null;
                    o3 = ((api.android.database.Cursor) arg1).getString(i3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = "\'.\n";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 4:
                    i3 = 3;
                    o3 = ((api.android.database.Cursor) arg1).getString(i3);
                    i4 = ((api.java.util.Map) o2).containsKey(o3);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    o4 = "constraintIndex";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    i4 = 2;
                    o4 = ((api.android.database.Cursor) arg1).getString(i4);
                    o5 = "cursor.getString(2)";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    ((api.java.util.Map) o2).put(o3, o4);
                    block = 1; continue;
                case 6:
                    arg1 = "Number of different violations discovered: ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.util.Map) o2).keySet();
                    iA0 = ((api.java.util.Set) arg1).size();
                    ((api.java.lang.StringBuilder) o0).append(iA0);
                    arg1 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o3 = "Number of rows in violation: ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "Violation(s) detected in the following constraint(s):\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.util.Map) o2).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = "\tParent Table = ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ", Foreign Key Constraint Index = ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    block = 7; continue;
                case 9:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }

    /** query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;Z)Landroid/database/Cursor; */
    public static Object query(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "db";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sqLiteQuery";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.room.util.DBUtil.query(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query$2(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "sqLiteQuery";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).query(arg2, arg4);
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    iA1 = (arg1 instanceof api.android.database.AbstractWindowedCursor ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 2:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.android.database.AbstractWindowedCursor.class);
                    arg3 = ((api.android.database.AbstractCursor) arg2).getCount();
                    iA3 = ((api.android.database.AbstractWindowedCursor) arg2).hasWindow();
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.android.database.AbstractWindowedCursor) arg2).getWindow();
                    iA1 = ((api.android.database.CursorWindow) arg2).getNumRows();
                    block = 5; continue;
                case 4:
                    iA1 = arg3;
                case 5:
                    if (iA1 >= arg3) { block = 7; continue; }
                case 6:
                    arg1 = api.androidx.room.util.CursorUtil.copyAndClose(arg1);
                case 7:
                    return arg1;
            }
        }
    }

    /** readVersion(Ljava/io/File;)I */
    public static int readVersion(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "databaseFile";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o0).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.h$b.a(o0, arg1);
                    arg1 = ((api.java.io.FileInputStream) arg1).getChannel();
                    i6 = 4;
                case 1:
                    try {
                        o7 = api.java.nio.ByteBuffer.allocate(i6);
                        l3 = 4L;
                        i5 = 1;
                        l1 = 60L;
                        o0 = arg1;
                        ((api.java.nio.channels.FileChannel) o0).tryLock(l1, l3, i5);
                        l0 = 60L;
                        ((api.java.nio.channels.FileChannel) arg1).position(l0);
                        i0 = ((api.java.nio.channels.FileChannel) arg1).read(o7);
                        if (i0 != i6) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.nio.ByteBuffer) o7).rewind();
                        i0 = ((api.java.nio.ByteBuffer) o7).getInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i1 = 0;
                    o1 = null;
                    api.y6.c.a(arg1, o1);
                    return i0;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o0 = api.java.io.IOException.$allocate();
                        o1 = "Bad database header, unable to read 4 bytes at offset 60";
                        ((api.java.io.IOException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o1 = caughtError;
                    api.y6.c.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
