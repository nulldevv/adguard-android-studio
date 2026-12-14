package com.google.android.material.sidesheet;

/** SideSheetCallback.java */
public abstract class SideSheetCallback implements com.google.android.material.sidesheet.SheetCallback {
    public SideSheetCallback() {}

    public void onLayout(android.view.View view) {

    }

    public abstract void onSlide(android.view.View view, float value);

    public abstract void onStateChanged(android.view.View view, int value);
}
