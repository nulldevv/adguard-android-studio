package com.adguard.mobile.multikit.common.ui.view;

/** ConstructSwitch.kt */
public final class ConstructSwitch$a implements android.view.View.OnTouchListener {
    public ConstructSwitch$a() {}

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int value = motionEvent.getActionMasked();
        if (value != 2) {
            return false;
        }
        return true;
    }
}
