package lowered.androidx.room;

/** androidx.room.RoomOpenHelper */
public final class RoomOpenHelper {
    /** Landroidx/room/RoomOpenHelper$Companion; */
    public static Object Companion;
    /** Landroidx/room/DatabaseConfiguration; */
    public Object configuration;
    /** Landroidx/room/RoomOpenHelper$Delegate; */
    public Object delegate;
    public String identityHash;
    public String legacyHash;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.RoomOpenHelper$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.RoomOpenHelper$Companion) o0).$init(o1);
        api.androidx.room.RoomOpenHelper.Companion = o0;
        return;
    }

    /** <init>(Landroidx/room/DatabaseConfiguration;Landroidx/room/RoomOpenHelper$Delegate;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "configuration";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "legacyHash";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "";
        ((api.androidx.room.RoomOpenHelper) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** <init>(Landroidx/room/DatabaseConfiguration;Landroidx/room/RoomOpenHelper$Delegate;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "configuration";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "identityHash";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "legacyHash";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        i0 = ((api.androidx.room.RoomOpenHelper$Delegate) arg2).version;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).$init(i0);
        ((api.androidx.room.RoomOpenHelper) self).configuration = arg1;
        ((api.androidx.room.RoomOpenHelper) self).delegate = arg2;
        ((api.androidx.room.RoomOpenHelper) self).identityHash = arg3;
        ((api.androidx.room.RoomOpenHelper) self).legacyHash = arg4;
        return;
    }

    /** checkIdentity(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void checkIdentity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.RoomOpenHelper.Companion;
                    i0 = ((api.androidx.room.RoomOpenHelper$Companion) o0).hasRoomMasterTable$room_runtime_release(arg1);
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
                    o1 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(o1);
                    arg1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).query(o0);
                case 2:
                    try {
                        i0 = ((api.android.database.Cursor) arg1).moveToFirst();
                        i1 = 0;
                        o1 = null;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = 0;
                        o0 = null;
                        o0 = ((api.android.database.Cursor) arg1).getString(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    o0 = caughtError;
                    block = 11; continue;
                case 6:
                    o0 = o1;
                case 7:
                    api.q7.c.a(arg1, o1);
                    arg1 = ((api.androidx.room.RoomOpenHelper) self).identityHash;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 != 0) { block = 15; continue; }
                case 8:
                    arg1 = ((api.androidx.room.RoomOpenHelper) self).legacyHash;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.room.RoomOpenHelper) self).identityHash;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ", found: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
                case 13:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    o0 = ((api.androidx.room.RoomOpenHelper$Delegate) o0).onValidateSchema(arg1);
                    i1 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).isValid;
                    if (i1 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o0).onPostMigrate(arg1);
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(arg1);
                case 15:
                    return;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Pre-packaged database has an invalid schema: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createMasterTableIfNotExists(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void createMasterTableIfNotExists(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        return;
    }

    /** updateIdentity(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void updateIdentity(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.room.RoomOpenHelper) self).createMasterTableIfNotExists(arg1);
        o0 = ((api.androidx.room.RoomOpenHelper) self).identityHash;
        o0 = api.androidx.room.RoomMasterTable.createInsertQuery(o0);
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        return;
    }

    /** onConfigure(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onConfigure(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).$parent$onConfigure(arg1);
        return;
    }

    /** onCreate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.room.RoomOpenHelper.Companion;
                    i0 = ((api.androidx.room.RoomOpenHelper$Companion) o0).hasEmptySchema$room_runtime_release(arg1);
                    o1 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o1).createAllTables(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    o0 = ((api.androidx.room.RoomOpenHelper$Delegate) o0).onValidateSchema(arg1);
                    i1 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).isValid;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Pre-packaged database has an invalid schema: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(arg1);
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o0).onCreate(arg1);
                    return;
            }
        }
    }

    /** onDowngrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onDowngrade(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.room.RoomOpenHelper) self).onUpgrade(arg1, arg2, arg3);
        return;
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "db";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).$parent$onOpen(arg1);
        ((api.androidx.room.RoomOpenHelper) self).checkIdentity(arg1);
        o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
        ((api.androidx.room.RoomOpenHelper$Delegate) o0).onOpen(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.room.RoomOpenHelper) self).configuration = arg1;
        return;
    }

    /** onUpgrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onUpgrade(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.room.RoomOpenHelper) self).configuration;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.room.DatabaseConfiguration) o0).migrationContainer;
                    o0 = ((api.androidx.room.RoomDatabase$MigrationContainer) o0).findMigrationPath(arg2, arg3);
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onPreMigrate(arg1);
                    oA2 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    arg3 = ((api.java.util.Iterator) oA2).hasNext();
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    oA3 = ((api.java.util.Iterator) oA2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.room.migration.Migration.class);
                    ((api.androidx.room.migration.Migration) oA3).migrate(arg1);
                    block = 3; continue;
                case 5:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    oA2 = ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onValidateSchema(arg1);
                    arg3 = ((api.androidx.room.RoomOpenHelper$ValidationResult) oA2).isValid;
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onPostMigrate(arg1);
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(arg1);
                    block = 11; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Migration didn\'t properly handle: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    oA2 = ((api.androidx.room.RoomOpenHelper$ValidationResult) oA2).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) oA3).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).configuration;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.androidx.room.DatabaseConfiguration) o0).isMigrationRequired(arg2, arg3);
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).dropAllTables(arg1);
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).createAllTables(arg1);
                case 11:
                    return;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "A migration from ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA2 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
