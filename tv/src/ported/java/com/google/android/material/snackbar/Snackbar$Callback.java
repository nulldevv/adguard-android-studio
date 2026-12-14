package com.google.android.material.snackbar;

/** Snackbar.java */
public class Snackbar$Callback extends com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback {
    public static final int DISMISS_EVENT_ACTION = 1;
    public static final int DISMISS_EVENT_CONSECUTIVE = 4;
    public static final int DISMISS_EVENT_MANUAL = 3;
    public static final int DISMISS_EVENT_SWIPE = 0;
    public static final int DISMISS_EVENT_TIMEOUT = 2;

    public Snackbar$Callback() {
        super();
    }

    public void onDismissed(com.google.android.material.snackbar.Snackbar snackbar, int value) {

    }

    public void onDismissed(Object object, int value) {
        com.google.android.material.snackbar.Snackbar snackbar = (com.google.android.material.snackbar.Snackbar) object;
        this.onDismissed(snackbar, value);
    }

    public void onShown(com.google.android.material.snackbar.Snackbar snackbar) {

    }

    public void onShown(Object object) {
        com.google.android.material.snackbar.Snackbar snackbar = (com.google.android.material.snackbar.Snackbar) object;
        this.onShown(snackbar);
    }
}
