package lowered.androidx.room.util;

/** FtsTableInfo.kt (androidx.room.util.FtsTableInfo$Companion) */
public final class FtsTableInfo$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.util.FtsTableInfo$Companion) self).$init();
        return;
    }

    /** readColumns(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Set; */
    public static Object readColumns(Object self, Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.V.b();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "PRAGMA table_info(`";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(tableName);
                    tableName = "`)";
                    ((api.java.lang.StringBuilder) o1).append(tableName);
                    tableName = ((api.java.lang.StringBuilder) o1).$toString();
                    database = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).query$2(tableName);
                case 1:
                    try {
                        iA2 = ((api.android.database.Cursor) database).getColumnCount();
                        if (iA2 <= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        tableName = "name";
                        iA2 = ((api.android.database.Cursor) database).getColumnIndex(tableName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.android.database.Cursor) database).moveToNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.android.database.Cursor) database).getString(iA2);
                        o2 = "cursor.getString(nameIndex)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        ((api.java.util.Set) o0).add(o1);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        tableName = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        tableName = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    iA2 = 0;
                    tableName = null;
                    api.q7.Closeable.a(database, tableName);
                    database = api.f7.V.a(o0);
                    return database;
                case 8:
                    try {
                        throw (Throwable) tableName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o0 = caughtError;
                    api.q7.Closeable.a(database, tableName);
                    throw (Throwable) o0;
            }
        }
    }

    /** readOptions(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Set; */
    public static Object readOptions(Object self, Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT * FROM sqlite_master WHERE `name` = \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(tableName);
                    iA2 = 39;
                    ((api.java.lang.StringBuilder) o0).append$3(iA2);
                    tableName = ((api.java.lang.StringBuilder) o0).$toString();
                    database = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).query$2(tableName);
                case 1:
                    try {
                        iA2 = ((api.android.database.Cursor) database).moveToFirst();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    o0 = "sql";
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    try {
                        iA2 = ((api.android.database.Cursor) database).getColumnIndexOrThrow(o0);
                        tableName = ((api.android.database.Cursor) database).getString(iA2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        tableName = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        tableName = "";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    i1 = 0;
                    o1 = null;
                    api.q7.Closeable.a(database, o1);
                    api.kotlin.jvm.internal.Intrinsics.f(tableName, o0);
                    database = ((api.androidx.room.util.FtsTableInfo$Companion) self).parseOptions(tableName);
                    return database;
                case 7:
                    try {
                        throw (Throwable) tableName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o0 = caughtError;
                    api.q7.Closeable.a(database, tableName);
                    throw (Throwable) o0;
            }
        }
    }

    /** parseOptions(Ljava/lang/String;)Ljava/util/Set; */
    public static Object parseOptions(Object self, Object createStatement) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "createStatement";
                    api.kotlin.jvm.internal.Intrinsics.g(createStatement, o0);
                    i0 = ((api.java.lang.CharSequence) createStatement).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    createStatement = api.f7.V.d();
                    return createStatement;
                case 2:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 40;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = createStatement;
                    i0 = api.N8.o.b0(o0, i1, i2, i3, i4, o5);
                    i1 = 1;
                    i0 = i0 + i1;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i3 = 41;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = createStatement;
                    i2 = api.N8.o.g0(o2, i3, i4, i5, i6, o7);
                    createStatement = ((api.java.lang.String) createStatement).substring(i0, i2);
                    o0 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(createStatement, o0);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o3).$init();
                    i4 = -1;
                    i6 = i5;
                    i7 = i6;
                case 3:
                    i8 = ((api.java.lang.CharSequence) createStatement).length();
                    if (i6 >= i8) { block = 43; continue; }
                case 4:
                    i8 = ((api.java.lang.CharSequence) createStatement).charAt(i6);
                    i9 = i7 + 1;
                    i10 = 39;
                    if (i8 != i10) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i10 = 34;
                    if (i8 != i10) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i10 = 96;
                    if (i8 != i10) { block = 15; continue; }
                case 9:
                    i7 = ((api.java.util.ArrayDeque) o3).isEmpty();
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o7 = api.java.lang.Character.valueOf(i8);
                    ((api.java.util.ArrayDeque) o3).push(o7);
                    block = 42; continue;
                case 11:
                    o7 = ((api.java.util.ArrayDeque) o3).peek();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Character.class);
                    if (o7 != null) { block = 13; continue; }
                case 12:
                    block = 42; continue;
                case 13:
                    i7 = ((api.java.lang.Character) o7).charValue();
                    if (i7 != i8) { block = 42; continue; }
                case 14:
                    ((api.java.util.ArrayDeque) o3).pop();
                    block = 42; continue;
                case 15:
                    i10 = 91;
                    if (i8 != i10) { block = 18; continue; }
                case 16:
                    i7 = ((api.java.util.ArrayDeque) o3).isEmpty();
                    if (i7 == 0) { block = 42; continue; }
                case 17:
                    o7 = api.java.lang.Character.valueOf(i8);
                    ((api.java.util.ArrayDeque) o3).push(o7);
                    block = 42; continue;
                case 18:
                    i11 = 93;
                    if (i8 != i11) { block = 24; continue; }
                case 19:
                    i7 = ((api.java.util.ArrayDeque) o3).isEmpty();
                    if (i7 != 0) { block = 42; continue; }
                case 20:
                    o7 = ((api.java.util.ArrayDeque) o3).peek();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Character.class);
                    if (o7 != null) { block = 22; continue; }
                case 21:
                    block = 42; continue;
                case 22:
                    i7 = ((api.java.lang.Character) o7).charValue();
                    if (i7 != i10) { block = 42; continue; }
                case 23:
                    ((api.java.util.ArrayDeque) o3).pop();
                    block = 42; continue;
                case 24:
                    i10 = 44;
                    if (i8 != i10) { block = 42; continue; }
                case 25:
                    i8 = ((api.java.util.ArrayDeque) o3).isEmpty();
                    if (i8 == 0) { block = 42; continue; }
                case 26:
                    i4 = i4 + 1;
                    o4 = ((api.java.lang.String) createStatement).substring(i4, i7);
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    i8 = ((api.java.lang.CharSequence) o4).length();
                    i8 = i8 - i1;
                    i10 = i5;
                    i11 = i10;
                case 27:
                    if (i10 > i8) { block = 41; continue; }
                case 28:
                    if (i11 != 0) { block = 30; continue; }
                case 29:
                    i12 = i10;
                    block = 31; continue;
                case 30:
                    i12 = i8;
                case 31:
                    i12 = ((api.java.lang.CharSequence) o4).charAt(i12);
                    i13 = 32;
                    i12 = api.kotlin.jvm.internal.Intrinsics.i(i12, i13);
                    if (i12 > 0) { block = 33; continue; }
                case 32:
                    i12 = i1;
                    block = 34; continue;
                case 33:
                    i12 = i5;
                case 34:
                    if (i11 != 0) { block = 38; continue; }
                case 35:
                    if (i12 != 0) { block = 37; continue; }
                case 36:
                    i11 = i1;
                    block = 27; continue;
                case 37:
                    i10 = i10 + 1;
                    block = 27; continue;
                case 38:
                    if (i12 != 0) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    i8 = i8 + -1;
                    block = 27; continue;
                case 41:
                    i8 = i8 + 1;
                    o4 = ((api.java.lang.CharSequence) o4).subSequence(i10, i8);
                    o4 = ((api.java.lang.Object) o4).$toString();
                    ((api.java.util.List) o2).add(o4);
                    i4 = i7;
                case 42:
                    i6 = i6 + 1;
                    i7 = i9;
                    block = 3; continue;
                case 43:
                    i4 = i4 + i1;
                    createStatement = ((api.java.lang.String) createStatement).substring(i4);
                    o0 = "this as java.lang.String).substring(startIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(createStatement, o0);
                    createStatement = api.N8.o.c1(createStatement);
                    createStatement = ((api.java.lang.Object) createStatement).$toString();
                    ((api.java.util.List) o2).add(createStatement);
                    createStatement = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) createStatement).$init();
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 44:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 50; continue; }
                case 45:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.androidx.room.util.FtsTableInfo.access$getFTS_OPTIONS$cp();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i6 = i5;
                case 46:
                    if (i6 >= i4) { block = 44; continue; }
                case 47:
                    o7 = ((Object[]) o3)[i6];
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i7 = api.N8.o.K(o2, o7, i5, i8, o9);
                    if (i7 == 0) { block = 49; continue; }
                case 48:
                    ((api.java.util.Collection) createStatement).add(o1);
                    block = 44; continue;
                case 49:
                    i6 = i6 + 1;
                    block = 46; continue;
                case 50:
                    createStatement = api.f7.q.d1(createStatement);
                    return createStatement;
            }
        }
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/FtsTableInfo; */
    public static Object read(Object self, Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.g(database, o0);
        o0 = "tableName";
        api.kotlin.jvm.internal.Intrinsics.g(tableName, o0);
        o0 = ((api.androidx.room.util.FtsTableInfo$Companion) self).readColumns(database, tableName);
        database = ((api.androidx.room.util.FtsTableInfo$Companion) self).readOptions(database, tableName);
        o1 = api.androidx.room.util.FtsTableInfo.$allocate();
        ((api.androidx.room.util.FtsTableInfo) o1).$init(tableName, o0, database);
        return o1;
    }
}
