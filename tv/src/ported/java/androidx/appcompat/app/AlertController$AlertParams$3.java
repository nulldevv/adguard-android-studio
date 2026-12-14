package androidx.appcompat.app;

/** AlertController.java */
class AlertController$AlertParams$3 implements android.widget.AdapterView.OnItemClickListener {
    final androidx.appcompat.app.AlertController$AlertParams this$0;
    final androidx.appcompat.app.AlertController val$dialog;

    public AlertController$AlertParams$3(androidx.appcompat.app.AlertController$AlertParams alertParams, androidx.appcompat.app.AlertController alertController) {
        this.this$0 = alertParams;
        this.val$dialog = alertController;
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.appcompat.app.AlertController$AlertParams alertParams = this.this$0;
        android.content.DialogInterface.OnClickListener onClickListener = alertParams.mOnClickListener;
        androidx.appcompat.app.AlertController alertController = this.val$dialog;
        androidx.appcompat.app.AppCompatDialog appCompatDialog = alertController.mDialog;
        onClickListener.onClick((android.content.DialogInterface) appCompatDialog, value);
        androidx.appcompat.app.AlertController$AlertParams alertParams2 = this.this$0;
        boolean flag = alertParams2.mIsSingleChoice;
        if (flag) {
            return;
        }
        androidx.appcompat.app.AlertController alertController2 = this.val$dialog;
        androidx.appcompat.app.AppCompatDialog appCompatDialog2 = alertController2.mDialog;
        appCompatDialog2.dismiss();
    }
}
