package lowered.androidx.room.util;

/** TableInfo.kt (androidx.room.util.TableInfoKt) */
public final class TableInfoKt {

    /** readColumns(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Map; */
    public static Object readColumns(Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o16 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0, i17 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    o1 = "name";
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "PRAGMA table_info(`";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = tableName;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "`)";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = database;
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o3).query$2(o2);
                case 1:
                    try {
                        i3 = ((api.android.database.Cursor) o2).getColumnCount();
                        i4 = 0;
                        o4 = null;
                        if (i3 > 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.n6.L.h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    api.y6.Closeable.a(o2, o4);
                    return o0;
                case 4:
                    o0 = caughtError;
                    o1 = o0;
                    block = 14; continue;
                case 5:
                    try {
                        i3 = ((api.android.database.Cursor) o2).getColumnIndex(o1);
                        i5 = ((api.android.database.Cursor) o2).getColumnIndex(o0);
                        o6 = "notnull";
                        i6 = ((api.android.database.Cursor) o2).getColumnIndex(o6);
                        o7 = "pk";
                        i7 = ((api.android.database.Cursor) o2).getColumnIndex(o7);
                        o8 = "dflt_value";
                        i8 = ((api.android.database.Cursor) o2).getColumnIndex(o8);
                        o9 = api.n6.L.c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i10 = ((api.android.database.Cursor) o2).moveToNext();
                        if (i10 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o10 = ((api.android.database.Cursor) o2).getString(i3);
                        o13 = ((api.android.database.Cursor) o2).getString(i5);
                        i11 = ((api.android.database.Cursor) o2).getInt(i6);
                        if (i11 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i11 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i14 = i11;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        i11 = 0;
                        o11 = null;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        i15 = ((api.android.database.Cursor) o2).getInt(i7);
                        o16 = ((api.android.database.Cursor) o2).getString(i8);
                        api.kotlin.jvm.internal.Intrinsics.e(o10, o1);
                        o12 = api.androidx.room.util.TableInfo$Column.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.e(o13, o0);
                        i17 = 2;
                        o11 = o12;
                        o4 = o12;
                        o12 = o10;
                        ((api.androidx.room.util.TableInfo$Column) o11).$init(o12, o13, i14, i15, o16, i17);
                        ((api.java.util.Map) o9).put(o10, o4);
                        i4 = 0;
                        o4 = null;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o0 = api.n6.L.b(o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    i1 = 0;
                    o1 = null;
                    api.y6.Closeable.a(o2, o1);
                    return o0;
                case 14:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o0 = caughtError;
                    o3 = o0;
                    api.y6.Closeable.a(o2, o1);
                    throw (Throwable) o3;
            }
        }
    }

    /** readForeignKeyFieldMappings(Landroid/database/Cursor;)Ljava/util/List; */
    public static Object readForeignKeyFieldMappings(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                    o1 = "seq";
                    i1 = ((api.android.database.Cursor) arg1).getColumnIndex(o1);
                    o2 = "from";
                    i2 = ((api.android.database.Cursor) arg1).getColumnIndex(o2);
                    o3 = "to";
                    i3 = ((api.android.database.Cursor) arg1).getColumnIndex(o3);
                    o4 = api.n6.q.c();
                case 1:
                    i5 = ((api.android.database.Cursor) arg1).moveToNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = api.androidx.room.util.TableInfo$ForeignKeyWithSequence.$allocate();
                    i6 = ((api.android.database.Cursor) arg1).getInt(i0);
                    i7 = ((api.android.database.Cursor) arg1).getInt(i1);
                    o8 = ((api.android.database.Cursor) arg1).getString(i2);
                    o9 = "cursor.getString(fromColumnIndex)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o9);
                    o9 = ((api.android.database.Cursor) arg1).getString(i3);
                    o10 = "cursor.getString(toColumnIndex)";
                    api.kotlin.jvm.internal.Intrinsics.e(o9, o10);
                    ((api.androidx.room.util.TableInfo$ForeignKeyWithSequence) o5).$init(i6, i7, o8, o9);
                    ((api.java.util.List) o4).add(o5);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.q.a(o4);
                    arg1 = api.n6.q.Q0(arg1);
                    return arg1;
            }
        }
    }

    /** readForeignKeys(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Set; */
    public static Object readForeignKeys(Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "PRAGMA foreign_key_list(`";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(tableName);
                    tableName = "`)";
                    ((api.java.lang.StringBuilder) o0).append(tableName);
                    tableName = ((api.java.lang.StringBuilder) o0).$toString();
                    database = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).query$2(tableName);
                case 1:
                    try {
                        tableName = "id";
                        iA1 = ((api.android.database.Cursor) database).getColumnIndex(tableName);
                        o0 = "seq";
                        i0 = ((api.android.database.Cursor) database).getColumnIndex(o0);
                        o1 = "table";
                        i1 = ((api.android.database.Cursor) database).getColumnIndex(o1);
                        o2 = "on_delete";
                        i2 = ((api.android.database.Cursor) database).getColumnIndex(o2);
                        o3 = "on_update";
                        i3 = ((api.android.database.Cursor) database).getColumnIndex(o3);
                        o4 = api.androidx.room.util.TableInfoKt.readForeignKeyFieldMappings(database);
                        i5 = -1;
                        ((api.android.database.Cursor) database).moveToPosition(i5);
                        o5 = api.n6.V.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i6 = ((api.android.database.Cursor) database).moveToNext();
                        if (i6 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        i6 = ((api.android.database.Cursor) database).getInt(i0);
                        if (i6 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i6 = ((api.android.database.Cursor) database).getInt(iA1);
                        o11 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o11).$init();
                        o12 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o12).$init();
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        o8 = ((api.java.lang.Iterable) o4).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i9 = ((api.java.util.Iterator) o8).hasNext();
                        if (i9 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o9 = ((api.java.util.Iterator) o8).next();
                        o10 = o9;
                        o10 = bridge.Runtime.cast(o10, api.androidx.room.util.TableInfo$ForeignKeyWithSequence.class);
                        i10 = ((api.androidx.room.util.TableInfo$ForeignKeyWithSequence) o10).getId();
                        if (i10 != i6) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.Collection) o7).add(o9);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        tableName = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o6 = ((api.java.lang.Iterable) o7).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        i7 = ((api.java.util.Iterator) o6).hasNext();
                        if (i7 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o7 = ((api.java.util.Iterator) o6).next();
                        o7 = bridge.Runtime.cast(o7, api.androidx.room.util.TableInfo$ForeignKeyWithSequence.class);
                        o8 = ((api.androidx.room.util.TableInfo$ForeignKeyWithSequence) o7).getFrom();
                        ((api.java.util.List) o11).add(o8);
                        o7 = ((api.androidx.room.util.TableInfo$ForeignKeyWithSequence) o7).getTo();
                        ((api.java.util.List) o12).add(o7);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        o6 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                        o8 = ((api.android.database.Cursor) database).getString(i1);
                        o7 = "cursor.getString(tableColumnIndex)";
                        api.kotlin.jvm.internal.Intrinsics.e(o8, o7);
                        o9 = ((api.android.database.Cursor) database).getString(i2);
                        o7 = "cursor.getString(onDeleteColumnIndex)";
                        api.kotlin.jvm.internal.Intrinsics.e(o9, o7);
                        o10 = ((api.android.database.Cursor) database).getString(i3);
                        o7 = "cursor.getString(onUpdateColumnIndex)";
                        api.kotlin.jvm.internal.Intrinsics.e(o10, o7);
                        o7 = o6;
                        ((api.androidx.room.util.TableInfo$ForeignKey) o7).$init(o8, o9, o10, o11, o12);
                        ((api.java.util.Set) o5).add(o6);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        tableName = api.n6.V.a(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    i0 = 0;
                    o0 = null;
                    api.y6.Closeable.a(database, o0);
                    return tableName;
                case 16:
                    try {
                        throw (Throwable) tableName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    o0 = caughtError;
                    api.y6.Closeable.a(database, tableName);
                    throw (Throwable) o0;
            }
        }
    }

    /** readIndex(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;Z)Landroidx/room/util/TableInfo$Index; */
    public static Object readIndex(Object database, Object name, int unique) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "PRAGMA index_xinfo(`";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(name);
                    o1 = "`)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    database = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).query$2(o0);
                case 1:
                    try {
                        o0 = "seqno";
                        i0 = ((api.android.database.Cursor) database).getColumnIndex(o0);
                        o1 = "cid";
                        i1 = ((api.android.database.Cursor) database).getColumnIndex(o1);
                        o2 = "name";
                        i2 = ((api.android.database.Cursor) database).getColumnIndex(o2);
                        o3 = "desc";
                        i3 = ((api.android.database.Cursor) database).getColumnIndex(o3);
                        i4 = 0;
                        o4 = null;
                        i5 = -1;
                        if (i0 == i5) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        if (i1 == i5) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        if (i2 == i5) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        if (i3 != i5) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o5 = api.java.util.TreeMap.$allocate();
                        ((api.java.util.TreeMap) o5).$init();
                        o6 = api.java.util.TreeMap.$allocate();
                        ((api.java.util.TreeMap) o6).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        i7 = ((api.android.database.Cursor) database).moveToNext();
                        if (i7 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i7 = ((api.android.database.Cursor) database).getInt(i1);
                        if (i7 >= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        i7 = ((api.android.database.Cursor) database).getInt(i0);
                        o8 = ((api.android.database.Cursor) database).getString(i2);
                        i9 = ((api.android.database.Cursor) database).getInt(i3);
                        if (i9 <= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o9 = "DESC";
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        name = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o9 = "ASC";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o10 = api.java.lang.Integer.valueOf(i7);
                        o11 = "columnName";
                        api.kotlin.jvm.internal.Intrinsics.e(o8, o11);
                        ((api.java.util.Map) o5).put(o10, o8);
                        o7 = api.java.lang.Integer.valueOf(i7);
                        ((api.java.util.Map) o6).put(o7, o9);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.java.util.TreeMap) o5).values();
                        o1 = "columnsMap.values";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                        o0 = api.n6.q.Z0(o0);
                        o1 = ((api.java.util.TreeMap) o6).values();
                        o2 = "ordersMap.values";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o1 = api.n6.q.Z0(o1);
                        o2 = api.androidx.room.util.TableInfo$Index.$allocate();
                        ((api.androidx.room.util.TableInfo$Index) o2).$init(name, unique, o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    api.y6.Closeable.a(database, o4);
                    return o2;
                case 17:
                    api.y6.Closeable.a(database, o4);
                    return o4;
                case 18:
                    try {
                        throw (Throwable) name;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    oA2 = caughtError;
                    api.y6.Closeable.a(database, name);
                    throw (Throwable) oA2;
            }
        }
    }

    /** readIndices(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Set; */
    public static Object readIndices(Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "PRAGMA index_list(`";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(tableName);
                    tableName = "`)";
                    ((api.java.lang.StringBuilder) o1).append(tableName);
                    tableName = ((api.java.lang.StringBuilder) o1).$toString();
                    tableName = ((api.androidx.sqlite.db.SupportSQLiteDatabase) database).query$2(tableName);
                case 1:
                    try {
                        i1 = ((api.android.database.Cursor) tableName).getColumnIndex(o0);
                        o2 = "origin";
                        i2 = ((api.android.database.Cursor) tableName).getColumnIndex(o2);
                        o3 = "unique";
                        i3 = ((api.android.database.Cursor) tableName).getColumnIndex(o3);
                        i4 = -1;
                        i5 = 0;
                        o5 = null;
                        if (i1 == i4) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 2:
                    try {
                        if (i2 == i4) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 3:
                    try {
                        if (i3 != i4) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 4:
                    try {
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 5:
                    try {
                        o4 = api.n6.V.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 6:
                    try {
                        i6 = ((api.android.database.Cursor) tableName).moveToNext();
                        if (i6 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.android.database.Cursor) tableName).getString(i2);
                        o7 = "c";
                        i6 = api.kotlin.jvm.internal.Intrinsics.a(o7, o6);
                        if (i6 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 8:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 9:
                    try {
                        o6 = ((api.android.database.Cursor) tableName).getString(i1);
                        i7 = ((api.android.database.Cursor) tableName).getInt(i3);
                        i8 = 1;
                        if (i7 != i8) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 11:
                    try {
                        i8 = 0;
                        o8 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 12:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.e(o6, o0);
                        o6 = api.androidx.room.util.TableInfoKt.readIndex(database, o6, i8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    api.y6.Closeable.a(tableName, o5);
                    return o5;
                case 15:
                    try {
                        ((api.java.util.Set) o4).add(o6);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        database = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        database = api.n6.V.a(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    api.y6.Closeable.a(tableName, o5);
                    return database;
                case 19:
                    api.y6.Closeable.a(tableName, o5);
                    return o5;
                case 20:
                    try {
                        throw (Throwable) database;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    o0 = caughtError;
                    api.y6.Closeable.a(tableName, database);
                    throw (Throwable) o0;
            }
        }
    }

    /** readTableInfo(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/TableInfo; */
    public static Object readTableInfo(Object database, Object tableName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.f(database, o0);
        o0 = "tableName";
        api.kotlin.jvm.internal.Intrinsics.f(tableName, o0);
        o0 = api.androidx.room.util.TableInfoKt.readColumns(database, tableName);
        o1 = api.androidx.room.util.TableInfoKt.readForeignKeys(database, tableName);
        database = api.androidx.room.util.TableInfoKt.readIndices(database, tableName);
        o2 = api.androidx.room.util.TableInfo.$allocate();
        ((api.androidx.room.util.TableInfo) o2).$init(tableName, o0, o1, database);
        return o2;
    }
}
