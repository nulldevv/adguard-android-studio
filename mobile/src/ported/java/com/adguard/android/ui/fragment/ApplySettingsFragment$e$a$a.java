package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$e$a$a implements android.view.View.OnTouchListener {
    public final t7.a e;

    public ApplySettingsFragment$e$a$a(t7.a item) {
        this.e = item;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent == null) {
            return true;
        }
        int value = motionEvent.getAction();
        if (value != 1) {
            return true;
        }
        t7.a item = this.e;
        item.invoke();
        return true;
    }
}
