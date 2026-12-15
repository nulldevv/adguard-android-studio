package lowered.androidx.room;

/** RoomOpenHelper.kt (androidx.room.RoomOpenHelper) */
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
    public static void initialize(Object self, Object configuration, Object delegate, Object legacyHash) throws Throwable {
        Object o0 = null;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = "legacyHash";
        api.kotlin.jvm.internal.Intrinsics.g(legacyHash, o0);
        o0 = "";
        ((api.androidx.room.RoomOpenHelper) self).$init(configuration, delegate, o0, legacyHash);
        return;
    }

    /** <init>(Landroidx/room/DatabaseConfiguration;Landroidx/room/RoomOpenHelper$Delegate;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object configuration, Object delegate, Object identityHash, Object legacyHash) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = "identityHash";
        api.kotlin.jvm.internal.Intrinsics.g(identityHash, o0);
        o0 = "legacyHash";
        api.kotlin.jvm.internal.Intrinsics.g(legacyHash, o0);
        i0 = ((api.androidx.room.RoomOpenHelper$Delegate) delegate).version;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).$init(i0);
        ((api.androidx.room.RoomOpenHelper) self).configuration = configuration;
        ((api.androidx.room.RoomOpenHelper) self).delegate = delegate;
        ((api.androidx.room.RoomOpenHelper) self).identityHash = identityHash;
        ((api.androidx.room.RoomOpenHelper) self).legacyHash = legacyHash;
        return;
    }

    /** checkIdentity(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void checkIdentity(Object self, Object db) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.room.RoomOpenHelper.Companion;
                    i0 = ((api.androidx.room.RoomOpenHelper$Companion) o0).hasRoomMasterTable(db);
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
                    o1 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery) o0).$init(o1);
                    db = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).query(o0);
                case 2:
                    try {
                        i0 = ((api.android.database.Cursor) db).moveToFirst();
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
                        o0 = ((api.android.database.Cursor) db).getString(i0);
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
                    api.q7.Closeable.a(db, o1);
                    db = ((api.androidx.room.RoomOpenHelper) self).identityHash;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(db, o0);
                    if (iA1 != 0) { block = 15; continue; }
                case 8:
                    db = ((api.androidx.room.RoomOpenHelper) self).legacyHash;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(db, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    db = api.java.lang.IllegalStateException.$allocate();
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
                    ((api.java.lang.IllegalStateException) db).$init(o0);
                    throw (Throwable) db;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                    api.q7.Closeable.a(db, o0);
                    throw (Throwable) o1;
                case 13:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    o0 = ((api.androidx.room.RoomOpenHelper$Delegate) o0).onValidateSchema(db);
                    i1 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).isValid;
                    if (i1 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o0).onPostMigrate(db);
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(db);
                case 15:
                    return;
                case 16:
                    db = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Pre-packaged database has an invalid schema: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) db).$init(o0);
                    throw (Throwable) db;
            }
        }
    }

    /** createMasterTableIfNotExists(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void createMasterTableIfNotExists(Object self, Object db) throws Throwable {
        Object o0 = null;
        o0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).execSQL(o0);
        return;
    }

    /** updateIdentity(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void updateIdentity(Object self, Object db) throws Throwable {
        Object o0 = null;
        ((api.androidx.room.RoomOpenHelper) self).createMasterTableIfNotExists(db);
        o0 = ((api.androidx.room.RoomOpenHelper) self).identityHash;
        o0 = api.androidx.room.RoomMasterTable.createInsertQuery(o0);
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).execSQL(o0);
        return;
    }

    /** onConfigure(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onConfigure(Object self, Object db) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.g(db, o0);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).onConfigure2(db);
        return;
    }

    /** onCreate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onCreate(Object self, Object db) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.Intrinsics.g(db, o0);
                    o0 = api.androidx.room.RoomOpenHelper.Companion;
                    i0 = ((api.androidx.room.RoomOpenHelper$Companion) o0).hasEmptySchema(db);
                    o1 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o1).createAllTables(db);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    o0 = ((api.androidx.room.RoomOpenHelper$Delegate) o0).onValidateSchema(db);
                    i1 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).isValid;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    db = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Pre-packaged database has an invalid schema: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) db).$init(o0);
                    throw (Throwable) db;
                case 4:
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(db);
                    o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) o0).onCreate(db);
                    return;
            }
        }
    }

    /** onDowngrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onDowngrade(Object self, Object db, int oldVersion, int newVersion) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.g(db, o0);
        ((api.androidx.room.RoomOpenHelper) self).onUpgrade(db, oldVersion, newVersion);
        return;
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object db) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.g(db, o0);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).onOpen2(db);
        ((api.androidx.room.RoomOpenHelper) self).checkIdentity(db);
        o0 = ((api.androidx.room.RoomOpenHelper) self).delegate;
        ((api.androidx.room.RoomOpenHelper$Delegate) o0).onOpen(db);
        iA1 = 0;
        db = null;
        ((api.androidx.room.RoomOpenHelper) self).configuration = db;
        return;
    }

    /** onUpgrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onUpgrade(Object self, Object db, int oldVersion, int newVersion) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.Intrinsics.g(db, o0);
                    o0 = ((api.androidx.room.RoomOpenHelper) self).configuration;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.room.DatabaseConfiguration) o0).migrationContainer;
                    o0 = ((api.androidx.room.RoomDatabase$MigrationContainer) o0).findMigrationPath(oldVersion, newVersion);
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onPreMigrate(db);
                    oA2 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    newVersion = ((api.java.util.Iterator) oA2).hasNext();
                    if (newVersion == 0) { block = 5; continue; }
                case 4:
                    oA3 = ((api.java.util.Iterator) oA2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.room.migration.Migration.class);
                    ((api.androidx.room.migration.Migration) oA3).migrate(db);
                    block = 3; continue;
                case 5:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    oA2 = ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onValidateSchema(db);
                    newVersion = ((api.androidx.room.RoomOpenHelper$ValidationResult) oA2).isValid;
                    if (newVersion == 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).onPostMigrate(db);
                    ((api.androidx.room.RoomOpenHelper) self).updateIdentity(db);
                    block = 11; continue;
                case 7:
                    db = api.java.lang.IllegalStateException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Migration didn\'t properly handle: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    oA2 = ((api.androidx.room.RoomOpenHelper$ValidationResult) oA2).expectedFoundMsg;
                    ((api.java.lang.StringBuilder) oA3).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalStateException) db).$init(oA2);
                    throw (Throwable) db;
                case 8:
                    o0 = ((api.androidx.room.RoomOpenHelper) self).configuration;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.androidx.room.DatabaseConfiguration) o0).isMigrationRequired(oldVersion, newVersion);
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).dropAllTables(db);
                    oA2 = ((api.androidx.room.RoomOpenHelper) self).delegate;
                    ((api.androidx.room.RoomOpenHelper$Delegate) oA2).createAllTables(db);
                case 11:
                    return;
                case 12:
                    db = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "A migration from ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(oldVersion);
                    oA2 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(newVersion);
                    oA2 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) db).$init(oA2);
                    throw (Throwable) db;
            }
        }
    }
}
