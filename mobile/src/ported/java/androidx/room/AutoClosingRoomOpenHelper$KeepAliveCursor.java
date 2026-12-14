package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
final class AutoClosingRoomOpenHelper$KeepAliveCursor implements android.database.Cursor {
    private final androidx.room.AutoCloser autoCloser;
    private final android.database.Cursor delegate;

    public AutoClosingRoomOpenHelper$KeepAliveCursor(android.database.Cursor delegate, androidx.room.AutoCloser autoCloser) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
    }

    public void close() {
        android.database.Cursor cursor = this.delegate;
        cursor.close();
        androidx.room.AutoCloser autoCloser2 = this.autoCloser;
        autoCloser2.decrementCountAndScheduleClose();
    }

    public void copyStringToBuffer(int value, android.database.CharArrayBuffer charArrayBuffer) {
        android.database.Cursor cursor = this.delegate;
        cursor.copyStringToBuffer(value, charArrayBuffer);
    }

    public void deactivate() {
        android.database.Cursor cursor = this.delegate;
        cursor.deactivate();
    }

    public byte[] getBlob(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getBlob(value);
    }

    public int getColumnCount() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getColumnCount();
    }

    public int getColumnIndex(String text) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getColumnIndex(text);
    }

    public int getColumnIndexOrThrow(String text) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getColumnIndexOrThrow(text);
    }

    public String getColumnName(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getColumnName(value);
    }

    public String[] getColumnNames() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getColumnNames();
    }

    public int getCount() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getCount();
    }

    public double getDouble(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getDouble(value);
    }

    public android.os.Bundle getExtras() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getExtras();
    }

    public float getFloat(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getFloat(value);
    }

    public int getInt(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getInt(value);
    }

    public long getLong(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getLong(value);
    }

    public android.net.Uri getNotificationUri() {
        android.database.Cursor cursor = this.delegate;
        return androidx.sqlite.db.SupportSQLiteCompat$Api19Impl.getNotificationUri(cursor);
    }

    public java.util.List getNotificationUris() {
        android.database.Cursor cursor = this.delegate;
        return androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.getNotificationUris(cursor);
    }

    public int getPosition() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getPosition();
    }

    public short getShort(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getShort(value);
    }

    public String getString(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getString(value);
    }

    public int getType(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.getType(value);
    }

    public boolean getWantsAllOnMoveCalls() {
        android.database.Cursor cursor = this.delegate;
        return cursor.getWantsAllOnMoveCalls();
    }

    public boolean isAfterLast() {
        android.database.Cursor cursor = this.delegate;
        return cursor.isAfterLast();
    }

    public boolean isBeforeFirst() {
        android.database.Cursor cursor = this.delegate;
        return cursor.isBeforeFirst();
    }

    public boolean isClosed() {
        android.database.Cursor cursor = this.delegate;
        return cursor.isClosed();
    }

    public boolean isFirst() {
        android.database.Cursor cursor = this.delegate;
        return cursor.isFirst();
    }

    public boolean isLast() {
        android.database.Cursor cursor = this.delegate;
        return cursor.isLast();
    }

    public boolean isNull(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.isNull(value);
    }

    public boolean move(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.move(value);
    }

    public boolean moveToFirst() {
        android.database.Cursor cursor = this.delegate;
        return cursor.moveToFirst();
    }

    public boolean moveToLast() {
        android.database.Cursor cursor = this.delegate;
        return cursor.moveToLast();
    }

    public boolean moveToNext() {
        android.database.Cursor cursor = this.delegate;
        return cursor.moveToNext();
    }

    public boolean moveToPosition(int value) {
        android.database.Cursor cursor = this.delegate;
        return cursor.moveToPosition(value);
    }

    public boolean moveToPrevious() {
        android.database.Cursor cursor = this.delegate;
        return cursor.moveToPrevious();
    }

    public void registerContentObserver(android.database.ContentObserver contentObserver) {
        android.database.Cursor cursor = this.delegate;
        cursor.registerContentObserver(contentObserver);
    }

    public void registerDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.database.Cursor cursor = this.delegate;
        cursor.registerDataSetObserver(dataSetObserver);
    }

    public boolean requery() {
        android.database.Cursor cursor = this.delegate;
        return cursor.requery();
    }

    public android.os.Bundle respond(android.os.Bundle bundle) {
        android.database.Cursor cursor = this.delegate;
        return cursor.respond(bundle);
    }

    public void setExtras(android.os.Bundle extras) {
        kotlin.jvm.internal.p.g((Object) extras, "extras");
        android.database.Cursor cursor = this.delegate;
        androidx.sqlite.db.SupportSQLiteCompat$Api23Impl.setExtras(cursor, extras);
    }

    public void setNotificationUri(android.content.ContentResolver contentResolver, android.net.Uri uri) {
        android.database.Cursor cursor = this.delegate;
        cursor.setNotificationUri(contentResolver, uri);
    }

    public void setNotificationUris(android.content.ContentResolver cr, java.util.List uris) {
        kotlin.jvm.internal.p.g((Object) cr, "cr");
        kotlin.jvm.internal.p.g((Object) uris, "uris");
        android.database.Cursor cursor = this.delegate;
        androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.setNotificationUris(cursor, cr, uris);
    }

    public void unregisterContentObserver(android.database.ContentObserver contentObserver) {
        android.database.Cursor cursor = this.delegate;
        cursor.unregisterContentObserver(contentObserver);
    }

    public void unregisterDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.database.Cursor cursor = this.delegate;
        cursor.unregisterDataSetObserver(dataSetObserver);
    }
}
