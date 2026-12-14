package com.google.android.material.snackbar;

/** SnackbarManager.java */
class SnackbarManager$SnackbarRecord {
    final java.lang.ref.WeakReference callback;
    int duration;
    boolean paused;

    public SnackbarManager$SnackbarRecord(int value, com.google.android.material.snackbar.SnackbarManager$Callback callback) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) callback);
        this.callback = weakReference;
        this.duration = value;
    }

    public boolean isSnackbar(com.google.android.material.snackbar.SnackbarManager$Callback callback) {
        if (callback == null) {
            return false;
        }
        java.lang.ref.WeakReference weakReference = this.callback;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        if (object != callback) {
            return false;
        }
        return true;
    }
}
