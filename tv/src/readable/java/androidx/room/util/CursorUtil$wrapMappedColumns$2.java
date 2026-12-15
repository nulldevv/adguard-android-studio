package androidx.room.util;

import V7.o;
import android.database.Cursor;
import android.database.CursorWrapper;
import kotlin.jvm.internal.p;

/** CursorUtil.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"},
    d2 = {"androidx/room/util/CursorUtil$wrapMappedColumns$2", "Landroid/database/CursorWrapper;", "getColumnIndex", "", "columnName", "", "room-runtime_release"},
    k = 1,
    mv = {1, 7, 1},
    xi = 48
)
public final class CursorUtil$wrapMappedColumns$2 extends CursorWrapper {
    final String[] $columnNames;
    final int[] $mapping;

    public CursorUtil$wrapMappedColumns$2(Cursor cursor, String[] strings, int[] indices) {
        super(cursor);
        this.$columnNames = strings;
        this.$mapping = indices;
    }

    public int getColumnIndex(String columnName) {
        p.f(columnName, "columnName");
        String[] strings = this.$columnNames;
        int[] indices = this.$mapping;
        int number = strings.length;
        int number2 = 0;

        for (int index = 0; number2 < number; index++) {
            if (o.x(strings[number2], columnName, true)) {
                return indices[index];
            }

            number2++;
        }

        return super.getColumnIndex(columnName);
    }
}
