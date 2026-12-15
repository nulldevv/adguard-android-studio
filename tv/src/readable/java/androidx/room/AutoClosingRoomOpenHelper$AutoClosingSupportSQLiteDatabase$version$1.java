package androidx.room;

import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.v;

/** AutoClosingRoomOpenHelper.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 7, 1},
    xi = 48
)
final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 extends v {
    public static final AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 INSTANCE = new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1();

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1() {
        super(SupportSQLiteDatabase.class, "version", "getVersion()I", 0);
    }

    public Object get(Object value) {
        return ((SupportSQLiteDatabase)value).getVersion();
    }

    public void set(Object value, Object value2) {
        ((SupportSQLiteDatabase)value).setVersion(((Number)value2).intValue());
    }
}
