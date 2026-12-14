package androidx.core.database.sqlite;

/** SQLiteCursorCompat.java */
public final class SQLiteCursorCompat {
    private SQLiteCursorCompat() {}

    public static void setFillWindowForwardOnly(android.database.sqlite.SQLiteCursor sQLiteCursor, boolean flag) {
        androidx.core.database.sqlite.SQLiteCursorCompat$Api28Impl.setFillWindowForwardOnly(sQLiteCursor, flag);
    }
}
