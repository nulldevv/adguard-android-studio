package lowered.androidx.room.util;

/** CursorUtil.kt (androidx.room.util.CursorUtil) */
public final class CursorUtil {

    /** copyAndClose(Landroid/database/Cursor;)Landroid/database/Cursor; */
    public static Object copyAndClose(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.android.database.MatrixCursor.$allocate();
                        o1 = ((api.android.database.Cursor) arg1).getColumnNames();
                        i2 = ((api.android.database.Cursor) arg1).getCount();
                        ((api.android.database.MatrixCursor) o0).$init(o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.android.database.Cursor) arg1).moveToNext();
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.android.database.Cursor) arg1).getColumnCount();
                        o1 = new api.java.lang.Object[i1];
                        i3 = ((api.android.database.Cursor) arg1).getColumnCount();
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        if (i4 >= i3) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.android.database.Cursor) arg1).getType(i4);
                        if (i5 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        i6 = 1;
                        if (i5 == i6) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i6 = 2;
                        if (i5 == i6) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i6 = 3;
                        if (i5 == i6) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i6 = 4;
                        if (i5 != i6) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o5 = ((api.android.database.Cursor) arg1).getBlob(i4);
                        ((Object[]) o1)[i4] = o5;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        o5 = ((api.android.database.Cursor) arg1).getString(i4);
                        ((Object[]) o1)[i4] = o5;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        l5 = Double.doubleToRawLongBits(((api.android.database.Cursor) arg1).getDouble(i4));
                        o5 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l5));
                        ((Object[]) o1)[i4] = o5;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        l5 = ((api.android.database.Cursor) arg1).getLong(i4);
                        o5 = api.java.lang.Long.valueOf(l5);
                        ((Object[]) o1)[i4] = o5;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        ((Object[]) o1)[i4] = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        i4 = i4 + 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        ((api.android.database.MatrixCursor) o0).addRow(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    block = 2; continue;
                case 20:
                    api.q7.Closeable.a(arg1, o2);
                    return o0;
                case 21:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    o1 = caughtError;
                    api.q7.Closeable.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** findColumnIndexBySuffix(Landroid/database/Cursor;Ljava/lang/String;)I */
    public static int findColumnIndexBySuffix(Object cursor, Object name) throws Throwable {
        int iA0 = 0;
        iA0 = -1;
        return iA0;
    }

    /** findColumnIndexBySuffix([Ljava/lang/String;Ljava/lang/String;)I */
    public static int findColumnIndexBySuffix2(Object columnNames, Object name) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o7 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "columnNames";
                    api.kotlin.jvm.internal.Intrinsics.g(columnNames, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(name);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    ((api.java.lang.StringBuilder) o2).append(name);
                    i1 = 96;
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    i3 = java.lang.reflect.Array.getLength(columnNames);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                    i6 = i5;
                case 1:
                    if (i5 >= i3) { block = 9; continue; }
                case 2:
                    o7 = ((Object[]) columnNames)[i5];
                    i8 = i6 + 1;
                    i9 = ((api.java.lang.String) o7).length();
                    i10 = ((api.java.lang.String) name).length();
                    i11 = 2;
                    i10 = i10 + i11;
                    if (i9 < i10) { block = 8; continue; }
                case 3:
                    i9 = 0;
                    o9 = null;
                    i10 = api.N8.o.w(o7, o0, i4, i11, o9);
                    if (i10 == 0) { block = 5; continue; }
                case 4:
                    return i6;
                case 5:
                    i10 = ((api.java.lang.String) o7).charAt(i4);
                    if (i10 != i1) { block = 8; continue; }
                case 6:
                    i7 = api.N8.o.w(o7, o2, i4, i11, o9);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    return i6;
                case 8:
                    i5 = i5 + 1;
                    i6 = i8;
                    block = 1; continue;
                case 9:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I */
    public static int getColumnIndex(Object arg1, Object name) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    i0 = ((api.android.database.Cursor) arg1).getColumnIndex(name);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 96;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(name);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = ((api.android.database.Cursor) arg1).getColumnIndex(o0);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = api.androidx.room.util.CursorUtil.findColumnIndexBySuffix(arg1, name);
                case 5:
                    return i0;
            }
        }
    }

    /** getColumnIndexOrThrow(Landroid/database/Cursor;Ljava/lang/String;)I */
    public static int getColumnIndexOrThrow(Object arg1, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    i0 = api.androidx.room.util.CursorUtil.getColumnIndex(arg1, name);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    try {
                        o1 = ((api.android.database.Cursor) arg1).getColumnNames();
                        arg1 = "c.columnNames";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
                        i8 = 63;
                        i9 = 0;
                        o9 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        arg1 = api.f7.i.e0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = "RoomCursorUtil";
                    o1 = "Cannot collect column names for debug purposes";
                    api.android.util.Log.d(o0, o1, arg1);
                    arg1 = "unknown";
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "column \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(name);
                    name = "\' does not exist. Available columns: ";
                    ((api.java.lang.StringBuilder) o1).append(name);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** useCursor(Landroid/database/Cursor;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object useCursor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = 1;
                case 1:
                    try {
                        arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(i0);
                    i1 = 0;
                    o1 = null;
                    api.q7.Closeable.a(arg1, o1);
                    api.kotlin.jvm.internal.o.a(i0);
                    return arg2;
                case 3:
                    arg2 = caughtError;
                case 4:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o1 = caughtError;
                    api.kotlin.jvm.internal.o.b(i0);
                    api.q7.Closeable.a(arg1, arg2);
                    api.kotlin.jvm.internal.o.a(i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** wrapMappedColumns(Landroid/database/Cursor;[Ljava/lang/String;[I)Landroid/database/Cursor; */
    public static Object wrapMappedColumns(Object cursor, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cursor";
                    api.kotlin.jvm.internal.Intrinsics.g(cursor, o0);
                    o0 = "columnNames";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "mapping";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.room.util.CursorUtil$wrapMappedColumns$2.$allocate();
                    ((api.androidx.room.util.CursorUtil$wrapMappedColumns$2) o0).$init(cursor, arg2, arg3);
                    return o0;
                case 2:
                    cursor = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Expected columnNames.length == mapping.length";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) cursor).$init(arg2);
                    throw (Throwable) cursor;
            }
        }
    }
}
