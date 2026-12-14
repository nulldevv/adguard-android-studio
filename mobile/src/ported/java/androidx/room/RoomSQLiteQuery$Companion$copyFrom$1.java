package androidx.room;

/** RoomSQLiteQuery.kt */
public final class RoomSQLiteQuery$Companion$copyFrom$1 implements androidx.sqlite.db.SupportSQLiteProgram {
    private final androidx.room.RoomSQLiteQuery $$delegate_0;

    public RoomSQLiteQuery$Companion$copyFrom$1(androidx.room.RoomSQLiteQuery roomSQLiteQuery) {
        this.$$delegate_0 = roomSQLiteQuery;
    }

    public void bindBlob(int value, byte[] value2) {
        kotlin.jvm.internal.p.g((Object) value2, "value");
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.bindBlob(value, value2);
    }

    public void bindDouble(int value, double value2) {
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.bindDouble(value, value2);
    }

    public void bindLong(int value, long value2) {
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.bindLong(value, value2);
    }

    public void bindNull(int value) {
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.bindNull(value);
    }

    public void bindString(int value, String value2) {
        kotlin.jvm.internal.p.g((Object) value2, "value");
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.bindString(value, value2);
    }

    public void clearBindings() {
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.clearBindings();
    }

    public void close() {
        androidx.room.RoomSQLiteQuery roomSQLiteQuery = this.$$delegate_0;
        roomSQLiteQuery.close();
    }
}
