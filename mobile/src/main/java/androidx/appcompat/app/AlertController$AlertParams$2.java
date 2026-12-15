package androidx.appcompat.app;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import androidx.appcompat.app.AlertController$AlertParams;
import androidx.appcompat.app.AlertController$RecycleListView;

/** AlertController.java */
class AlertController$AlertParams$2 extends CursorAdapter {
    private final int mIsCheckedIndex;
    private final int mLabelIndex;
    final AlertController$AlertParams this$0;
    final AlertController val$dialog;
    final AlertController$RecycleListView val$listView;

    public AlertController$AlertParams$2(AlertController$AlertParams this$0, Context context, Cursor cursor, boolean flag, AlertController$RecycleListView val$listView, AlertController val$dialog) {
        super(context, cursor, flag);
        this.this$0 = this$0;
        this.val$listView = val$listView;
        this.val$dialog = val$dialog;
        Cursor cursor2 = this.getCursor();
        this.mLabelIndex = cursor2.getColumnIndexOrThrow(this$0.mLabelColumn);
        this.mIsCheckedIndex = cursor2.getColumnIndexOrThrow(this$0.mIsCheckedColumn);
    }

    public void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView)view.findViewById(16908308)).setText(cursor.getString(this.mLabelIndex));
        AlertController$RecycleListView recycleListView = this.val$listView;
        int position = cursor.getPosition();
        int number = cursor.getInt(this.mIsCheckedIndex);
        boolean flag = true;
        if (number != 1) {
            flag = false;
        }

        recycleListView.setItemChecked(position, flag);
    }

    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.this$0.mInflater.inflate(this.val$dialog.mMultiChoiceItemLayout, viewGroup, false);
    }
}
