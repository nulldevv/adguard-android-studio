package androidx.appcompat.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController$AlertParams;
import androidx.appcompat.app.AlertController$RecycleListView;

/** AlertController.java */
class AlertController$AlertParams$1 extends ArrayAdapter {
    final AlertController$AlertParams this$0;
    final AlertController$RecycleListView val$listView;

    public AlertController$AlertParams$1(AlertController$AlertParams this$0, Context context, int number, int number2, CharSequence[] values, AlertController$RecycleListView val$listView) {
        super(context, number, number2, values);
        this.this$0 = this$0;
        this.val$listView = val$listView;
    }

    public View getView(int number, View view, ViewGroup viewGroup) {
        View view2 = super.getView(number, view, viewGroup);
        boolean[] values = this.this$0.mCheckedItems;
        if (values != null && values[number]) {
            this.val$listView.setItemChecked(number, true);
        }

        return view2;
    }
}
