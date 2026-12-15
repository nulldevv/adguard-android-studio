package androidx.cursoradapter.widget;

import android.database.ContentObserver;
import android.os.Handler;

/** CursorAdapter.java */
class CursorAdapter$ChangeObserver extends ContentObserver {
    final CursorAdapter this$0;

    public CursorAdapter$ChangeObserver(CursorAdapter this$0) {
        super(new Handler());
        this.this$0 = this$0;
    }

    public boolean deliverSelfNotifications() {
        return true;
    }

    public void onChange(boolean flag) {
        this.this$0.onContentChanged();
    }
}
