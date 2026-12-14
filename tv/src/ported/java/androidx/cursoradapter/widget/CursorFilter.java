package androidx.cursoradapter.widget;

/** CursorFilter.java */
class CursorFilter extends android.widget.Filter {
    androidx.cursoradapter.widget.CursorFilter$CursorFilterClient mClient;

    public CursorFilter(androidx.cursoradapter.widget.CursorFilter$CursorFilterClient cursorFilterClient) {
        super();
        this.mClient = cursorFilterClient;
    }

    public CharSequence convertResultToString(Object object) {
        androidx.cursoradapter.widget.CursorFilter$CursorFilterClient cursorFilterClient = this.mClient;
        android.database.Cursor cursor = (android.database.Cursor) object;
        return cursorFilterClient.convertToString(cursor);
    }

    public android.widget.Filter.FilterResults performFiltering(CharSequence charSequence) {
        androidx.cursoradapter.widget.CursorFilter$CursorFilterClient cursorFilterClient = this.mClient;
        android.database.Cursor cursor = cursorFilterClient.runQueryOnBackgroundThread(charSequence);
        android.widget.Filter.FilterResults filterResults = new android.widget.Filter.FilterResults();
        if (cursor == null) {
            filterResults.count = 0;
            filterResults.values = null;
            return filterResults;
        }
        int value = cursor.getCount();
        filterResults.count = value;
        filterResults.values = cursor;
        return filterResults;
    }

    public void publishResults(CharSequence charSequence, android.widget.Filter.FilterResults filterResults) {
        androidx.cursoradapter.widget.CursorFilter$CursorFilterClient cursorFilterClient = this.mClient;
        android.database.Cursor cursor = cursorFilterClient.getCursor();
        Object object = filterResults.values;
        if (object == null) {
            return;
        }
        if (object == cursor) {
            return;
        }
        androidx.cursoradapter.widget.CursorFilter$CursorFilterClient cursorFilterClient2 = this.mClient;
        android.database.Cursor cursor2 = (android.database.Cursor) object;
        cursorFilterClient2.changeCursor(cursor2);
    }
}
