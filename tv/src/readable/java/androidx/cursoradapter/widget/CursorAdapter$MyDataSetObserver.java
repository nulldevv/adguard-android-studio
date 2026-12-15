package androidx.cursoradapter.widget;

import android.database.DataSetObserver;

/** CursorAdapter.java */
class CursorAdapter$MyDataSetObserver extends DataSetObserver {
    final CursorAdapter this$0;

    public CursorAdapter$MyDataSetObserver(CursorAdapter this$0) {
        this.this$0 = this$0;
    }

    public void onChanged() {
        CursorAdapter cursorAdapter = this.this$0;
        cursorAdapter.mDataValid = true;
        cursorAdapter.notifyDataSetChanged();
    }

    public void onInvalidated() {
        CursorAdapter cursorAdapter = this.this$0;
        cursorAdapter.mDataValid = false;
        cursorAdapter.notifyDataSetInvalidated();
    }
}
