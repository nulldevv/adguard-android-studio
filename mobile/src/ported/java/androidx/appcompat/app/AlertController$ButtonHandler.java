package androidx.appcompat.app;

/** AlertController.java */
final class AlertController$ButtonHandler extends android.os.Handler {
    private static final int MSG_DISMISS_DIALOG = 1;
    private java.lang.ref.WeakReference mDialog;

    public AlertController$ButtonHandler(android.content.DialogInterface dialogInterface) {
        super();
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) dialogInterface);
        this.mDialog = weakReference;
    }

    public void handleMessage(android.os.Message message) {
        int value = message.what;
        if (value == -3) {
            Object object = message.obj;
            android.content.DialogInterface.OnClickListener onClickListener = (android.content.DialogInterface.OnClickListener) object;
            java.lang.ref.WeakReference weakReference = this.mDialog;
            Object object2 = ((java.lang.ref.Reference) weakReference).get();
            android.content.DialogInterface dialogInterface = (android.content.DialogInterface) object2;
            int value2 = message.what;
            onClickListener.onClick(dialogInterface, value2);
            return;
        }
        if (value == -2) {
            Object object3 = message.obj;
            android.content.DialogInterface.OnClickListener onClickListener2 = (android.content.DialogInterface.OnClickListener) object3;
            java.lang.ref.WeakReference weakReference2 = this.mDialog;
            Object object4 = ((java.lang.ref.Reference) weakReference2).get();
            android.content.DialogInterface dialogInterface2 = (android.content.DialogInterface) object4;
            int value3 = message.what;
            onClickListener2.onClick(dialogInterface2, value3);
            return;
        }
        if (value == -1) {
            Object object5 = message.obj;
            android.content.DialogInterface.OnClickListener onClickListener3 = (android.content.DialogInterface.OnClickListener) object5;
            java.lang.ref.WeakReference weakReference3 = this.mDialog;
            Object object6 = ((java.lang.ref.Reference) weakReference3).get();
            android.content.DialogInterface dialogInterface3 = (android.content.DialogInterface) object6;
            int value4 = message.what;
            onClickListener3.onClick(dialogInterface3, value4);
            return;
        }
        if (value == 1) {
            Object object7 = message.obj;
            android.content.DialogInterface dialogInterface4 = (android.content.DialogInterface) object7;
            dialogInterface4.dismiss();
            return;
        }
    }
}
