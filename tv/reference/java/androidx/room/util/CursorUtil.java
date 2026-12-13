package androidx.room.util;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.database.MatrixCursor;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.io.IOException;
import p197V7.StringsJVM;
import p386n6._Arrays;
import p496y6.Closeable;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.InlineMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CursorUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a#\u0010\u0003\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007\u001a)\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010\u001a/\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u0012*\u00020\u00012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\u00120\u0014H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"}, m19802d2 = {"copyAndClose", "Landroid/database/Cursor;", "c", "findColumnIndexBySuffix", "", "cursor", Action.NAME_ATTRIBUTE, "", "columnNames", "", "([Ljava/lang/String;Ljava/lang/String;)I", "getColumnIndex", "getColumnIndexOrThrow", "wrapMappedColumns", "mapping", "", "(Landroid/database/Cursor;[Ljava/lang/String;[I)Landroid/database/Cursor;", "useCursor", "R", "block", "Lkotlin/Function1;", "(Landroid/database/Cursor;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "room-runtime_release"}, m19803k = 2, m19804mv = {1, 7, 1}, m19806xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class CursorUtil {
    public static final Cursor copyAndClose(Cursor c9) throws IOException {
        Intrinsics.m19859f(c9, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(c9.getColumnNames(), c9.getCount());
            while (c9.moveToNext()) {
                Object[] objArr = new Object[c9.getColumnCount()];
                int columnCount = c9.getColumnCount();
                for (int i9 = 0; i9 < columnCount; i9++) {
                    int type = c9.getType(i9);
                    if (type == 0) {
                        objArr[i9] = null;
                    } else if (type == 1) {
                        objArr[i9] = Long.valueOf(c9.getLong(i9));
                    } else if (type == 2) {
                        objArr[i9] = Double.valueOf(c9.getDouble(i9));
                    } else if (type == 3) {
                        objArr[i9] = c9.getString(i9);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i9] = c9.getBlob(i9);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            Closeable.m26207a(c9, null);
            return matrixCursor;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(c9, th);
                throw th2;
            }
        }
    }

    private static final int findColumnIndexBySuffix(Cursor cursor, String str) {
        return -1;
    }

    public static final int getColumnIndex(Cursor c9, String name) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(name, "name");
        int columnIndex = c9.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c9.getColumnIndex('`' + name + '`');
        return columnIndex2 >= 0 ? columnIndex2 : findColumnIndexBySuffix(c9, name);
    }

    public static final int getColumnIndexOrThrow(Cursor c9, String name) {
        String strM22195b0;
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(name, "name");
        int columnIndex = getColumnIndex(c9, name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = c9.getColumnNames();
            Intrinsics.m19858e(columnNames, "c.columnNames");
            strM22195b0 = _Arrays.m22195b0(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e9) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e9);
            strM22195b0 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + strM22195b0);
    }

    public static final <R> R useCursor(Cursor cursor, Function1<? super Cursor, ? extends R> block) throws IOException {
        Intrinsics.m19859f(cursor, "<this>");
        Intrinsics.m19859f(block, "block");
        try {
            R rInvoke = block.invoke(cursor);
            InlineMarker.m19852b(1);
            Closeable.m26207a(cursor, null);
            InlineMarker.m19851a(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                InlineMarker.m19852b(1);
                Closeable.m26207a(cursor, th);
                InlineMarker.m19851a(1);
                throw th2;
            }
        }
    }

    public static final Cursor wrapMappedColumns(Cursor cursor, final String[] columnNames, final int[] mapping) {
        Intrinsics.m19859f(cursor, "cursor");
        Intrinsics.m19859f(columnNames, "columnNames");
        Intrinsics.m19859f(mapping, "mapping");
        if (columnNames.length == mapping.length) {
            return new CursorWrapper(cursor) { // from class: androidx.room.util.CursorUtil.wrapMappedColumns.2
                @Override // android.database.CursorWrapper, android.database.Cursor
                public int getColumnIndex(String columnName) {
                    Intrinsics.m19859f(columnName, "columnName");
                    String[] strArr = columnNames;
                    int[] iArr = mapping;
                    int length = strArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length) {
                        int i11 = i10 + 1;
                        if (StringsJVM.m7142x(strArr[i9], columnName, true)) {
                            return iArr[i10];
                        }
                        i9++;
                        i10 = i11;
                    }
                    return super.getColumnIndex(columnName);
                }
            };
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length".toString());
    }

    @VisibleForTesting(otherwise = 2)
    public static final int findColumnIndexBySuffix(String[] columnNames, String name) {
        Intrinsics.m19859f(columnNames, "columnNames");
        Intrinsics.m19859f(name, "name");
        String str = CoreConstants.DOT + name;
        String str2 = CoreConstants.DOT + name + '`';
        int length = columnNames.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            String str3 = columnNames[i9];
            int i11 = i10 + 1;
            if (str3.length() >= name.length() + 2) {
                if (StringsJVM.m7141w(str3, str, false, 2, null)) {
                    return i10;
                }
                if (str3.charAt(0) == '`' && StringsJVM.m7141w(str3, str2, false, 2, null)) {
                    return i10;
                }
            }
            i9++;
            i10 = i11;
        }
        return -1;
    }
}
