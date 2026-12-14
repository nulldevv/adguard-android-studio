package com.google.android.material.snackbar;

/** BaseTransientBottomBar.java */
class BaseTransientBottomBar$1 implements android.os.Handler.Callback {
    public BaseTransientBottomBar$1() {}

    public boolean handleMessage(android.os.Message message) {
        int value = message.what;
        if (value == 0) {
            Object object = message.obj;
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar = (com.google.android.material.snackbar.BaseTransientBottomBar) object;
            baseTransientBottomBar.showView();
            return true;
        }
        if (value == 1) {
            Object object2 = message.obj;
            com.google.android.material.snackbar.BaseTransientBottomBar baseTransientBottomBar2 = (com.google.android.material.snackbar.BaseTransientBottomBar) object2;
            int value2 = message.arg1;
            baseTransientBottomBar2.hideView(value2);
            return true;
        }
        return false;
    }
}
