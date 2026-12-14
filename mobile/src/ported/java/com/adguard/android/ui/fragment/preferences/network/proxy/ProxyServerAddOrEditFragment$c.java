package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt */
public final class ProxyServerAddOrEditFragment$c implements android.view.View.OnTouchListener {
    public final L4.b e;

    public ProxyServerAddOrEditFragment$c(L4.b popup) {
        kotlin.jvm.internal.p.g((Object) popup, "popup");
        this.e = popup;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int value = motionEvent.getAction();
        if (value != 0) {
            return false;
        }
        L4.b item = this.e;
        item.show();
        return false;
    }
}
