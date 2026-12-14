package io.sentry.android.sqlite;

/** SentryCrossProcessCursor.kt */
public final class b implements android.database.CrossProcessCursor {
    public final android.database.CrossProcessCursor e;
    public final io.sentry.android.sqlite.a i;
    public final String j;
    public boolean k;

    public b(android.database.CrossProcessCursor delegate, io.sentry.android.sqlite.a spanManager, String sql) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) spanManager, "spanManager");
        kotlin.jvm.internal.p.f((Object) sql, "sql");
        this.e = delegate;
        this.i = spanManager;
        this.j = sql;
    }

    public static final android.database.CrossProcessCursor f(io.sentry.android.sqlite.b item) {
        return item.e;
    }

    public void close() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).close();
    }

    public void copyStringToBuffer(int value, android.database.CharArrayBuffer charArrayBuffer) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).copyStringToBuffer(value, charArrayBuffer);
    }

    public void deactivate() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).deactivate();
    }

    public void fillWindow(int value, android.database.CursorWindow cursorWindow) {
        boolean flag = this.k;
        if (!flag) {
            this.k = true;
            io.sentry.android.sqlite.a item = this.i;
            String text = this.j;
            io.sentry.android.sqlite.b$a item2 = new io.sentry.android.sqlite.b$a(this, value, cursorWindow);
            item.a(text, (B6.a) item2);
            return;
        }
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        crossProcessCursor.fillWindow(value, cursorWindow);
    }

    public byte[] getBlob(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getBlob(value);
    }

    public int getColumnCount() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getColumnCount();
    }

    public int getColumnIndex(String text) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getColumnIndex(text);
    }

    public int getColumnIndexOrThrow(String text) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getColumnIndexOrThrow(text);
    }

    public String getColumnName(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getColumnName(value);
    }

    public String[] getColumnNames() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getColumnNames();
    }

    public int getCount() {
        boolean flag = this.k;
        if (!flag) {
            this.k = true;
            io.sentry.android.sqlite.a item = this.i;
            String text = this.j;
            io.sentry.android.sqlite.b$b item2 = new io.sentry.android.sqlite.b$b(this);
            Object object = item.a(text, (B6.a) item2);
            Number number = (Number) object;
            return number.intValue();
        }
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getCount();
    }

    public double getDouble(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getDouble(value);
    }

    public android.os.Bundle getExtras() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getExtras();
    }

    public float getFloat(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getFloat(value);
    }

    public int getInt(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getInt(value);
    }

    public long getLong(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getLong(value);
    }

    public android.net.Uri getNotificationUri() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getNotificationUri();
    }

    public int getPosition() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getPosition();
    }

    public short getShort(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getShort(value);
    }

    public String getString(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getString(value);
    }

    public int getType(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getType(value);
    }

    public boolean getWantsAllOnMoveCalls() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).getWantsAllOnMoveCalls();
    }

    public android.database.CursorWindow getWindow() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return crossProcessCursor.getWindow();
    }

    public boolean isAfterLast() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isAfterLast();
    }

    public boolean isBeforeFirst() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isBeforeFirst();
    }

    public boolean isClosed() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isClosed();
    }

    public boolean isFirst() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isFirst();
    }

    public boolean isLast() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isLast();
    }

    public boolean isNull(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).isNull(value);
    }

    public boolean move(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).move(value);
    }

    public boolean moveToFirst() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).moveToFirst();
    }

    public boolean moveToLast() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).moveToLast();
    }

    public boolean moveToNext() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).moveToNext();
    }

    public boolean moveToPosition(int value) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).moveToPosition(value);
    }

    public boolean moveToPrevious() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).moveToPrevious();
    }

    public boolean onMove(int value, int value2) {
        boolean flag = this.k;
        if (!flag) {
            this.k = true;
            io.sentry.android.sqlite.a item = this.i;
            String text = this.j;
            io.sentry.android.sqlite.b$c item2 = new io.sentry.android.sqlite.b$c(this, value, value2);
            Object object = item.a(text, (B6.a) item2);
            Boolean item3 = (Boolean) object;
            return item3.booleanValue();
        }
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return crossProcessCursor.onMove(value, value2);
    }

    public void registerContentObserver(android.database.ContentObserver contentObserver) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).registerContentObserver(contentObserver);
    }

    public void registerDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).registerDataSetObserver(dataSetObserver);
    }

    public boolean requery() {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).requery();
    }

    public android.os.Bundle respond(android.os.Bundle bundle) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        return ((android.database.Cursor) crossProcessCursor).respond(bundle);
    }

    public void setExtras(android.os.Bundle bundle) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).setExtras(bundle);
    }

    public void setNotificationUri(android.content.ContentResolver contentResolver, android.net.Uri uri) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).setNotificationUri(contentResolver, uri);
    }

    public void unregisterContentObserver(android.database.ContentObserver contentObserver) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).unregisterContentObserver(contentObserver);
    }

    public void unregisterDataSetObserver(android.database.DataSetObserver dataSetObserver) {
        android.database.CrossProcessCursor crossProcessCursor = this.e;
        ((android.database.Cursor) crossProcessCursor).unregisterDataSetObserver(dataSetObserver);
    }
}
