package androidx.room;

import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.v;

/** AutoClosingRoomOpenHelper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 7, 1},
    xi = 48
)
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1 extends v {
    public static final AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1 INSTANCE = new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1();

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1() {
        super(SupportSQLiteDatabase.class, "pageSize", "getPageSize()J", 0);
    }

    public Object get(Object value) {
        return ((SupportSQLiteDatabase)value).getPageSize();
    }

    public void set(Object value, Object value2) {
        ((SupportSQLiteDatabase)value).setPageSize(((Number)value2).longValue());
    }
}
