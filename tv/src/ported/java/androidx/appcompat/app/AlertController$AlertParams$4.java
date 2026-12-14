package androidx.appcompat.app;

/** AlertController.java */
class AlertController$AlertParams$4 implements android.widget.AdapterView.OnItemClickListener {
    final androidx.appcompat.app.AlertController$AlertParams this$0;
    final androidx.appcompat.app.AlertController val$dialog;
    final androidx.appcompat.app.AlertController$RecycleListView val$listView;

    public AlertController$AlertParams$4(androidx.appcompat.app.AlertController$AlertParams alertParams, androidx.appcompat.app.AlertController$RecycleListView recycleListView, androidx.appcompat.app.AlertController alertController) {
        this.this$0 = alertParams;
        this.val$listView = recycleListView;
        this.val$dialog = alertController;
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.app.AlertController$AlertParams alertParams = this.this$0;
        boolean[] array = alertParams.mCheckedItems;
        if (array == null) {
            androidx.appcompat.app.AlertController$AlertParams alertParams2 = this.this$0;
            android.content.DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener = alertParams2.mOnCheckboxClickListener;
            androidx.appcompat.app.AlertController alertController = this.val$dialog;
            androidx.appcompat.app.AppCompatDialog appCompatDialog = alertController.mDialog;
            androidx.appcompat.app.AlertController$RecycleListView recycleListView = this.val$listView;
            boolean flag = ((android.widget.AbsListView) recycleListView).isItemChecked(value);
            onMultiChoiceClickListener.onClick((android.content.DialogInterface) appCompatDialog, value, flag);
            return;
        }
        androidx.appcompat.app.AlertController$RecycleListView recycleListView2 = this.val$listView;
        boolean flag2 = ((android.widget.AbsListView) recycleListView2).isItemChecked(value);
        array[value] = flag2;
        androidx.appcompat.app.AlertController$AlertParams alertParams3 = this.this$0;
        android.content.DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener2 = alertParams3.mOnCheckboxClickListener;
        androidx.appcompat.app.AlertController alertController2 = this.val$dialog;
        androidx.appcompat.app.AppCompatDialog appCompatDialog2 = alertController2.mDialog;
        androidx.appcompat.app.AlertController$RecycleListView recycleListView3 = this.val$listView;
        boolean flag3 = ((android.widget.AbsListView) recycleListView3).isItemChecked(value);
        onMultiChoiceClickListener2.onClick((android.content.DialogInterface) appCompatDialog2, value, flag3);
    }
}
