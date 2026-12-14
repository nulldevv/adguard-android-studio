package com.google.android.material.snackbar;

/** SnackbarManager.java */
class SnackbarManager$1 implements android.os.Handler.Callback {
    final com.google.android.material.snackbar.SnackbarManager this$0;

    public SnackbarManager$1(com.google.android.material.snackbar.SnackbarManager snackbarManager) {
        this.this$0 = snackbarManager;
    }

    public boolean handleMessage(android.os.Message message) {
        int value = message.what;
        if (value == 0) {
            com.google.android.material.snackbar.SnackbarManager snackbarManager = this.this$0;
            Object object = message.obj;
            com.google.android.material.snackbar.SnackbarManager$SnackbarRecord snackbarRecord = (com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) object;
            snackbarManager.handleTimeout(snackbarRecord);
            return true;
        }
        return false;
    }
}
