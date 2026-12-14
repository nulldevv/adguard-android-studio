package com.google.android.material.sidesheet;

/** SheetCallback.java */
interface SheetCallback {
    void onSlide(android.view.View view, float value);

    void onStateChanged(android.view.View view, int value);
}
