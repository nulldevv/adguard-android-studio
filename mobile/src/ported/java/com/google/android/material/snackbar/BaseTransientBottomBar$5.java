package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$5 implements com.google.android.material.snackbar.SnackbarManager$Callback {
    final com.google.android.material.snackbar.BaseTransientBottomBar this$0;

    public BaseTransientBottomBar$5(com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar) {
        this.this$0 = baseTransientBottomBar;
    }

    public void dismiss(int value) {
        android.os.Handler handler2 = com.google.android.material.snackbar.BaseTransientBottomBar.handler;
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        android.os.Message message = handler2.obtainMessage(1, value, 0, (Object) baseTransientBottomBar);
        handler2.sendMessage(message);
    }

    public void show() {
        android.os.Handler handler2 = com.google.android.material.snackbar.BaseTransientBottomBar.handler;
        com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = this.this$0;
        android.os.Message message = handler2.obtainMessage(0, (Object) baseTransientBottomBar);
        handler2.sendMessage(message);
    }
}
