package com.adguard.android.ui.activity;

/** View.kt */
public final class PrivateBrowserActivity$g implements Runnable {
    public final android.view.View e;
    public final android.view.View i;

    public PrivateBrowserActivity$g(android.view.View view, android.view.View view2) {
        this.e = view;
        this.i = view2;
    }

    public final void run() {
        android.view.View view = this.i;
        int value = i3.f.w;
        android.view.View view2 = view.findViewById(value);
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
            android.view.View view3 = this.i;
            view3.sendAccessibilityEvent(32);
            return;
        }
        android.view.View view4 = this.i;
        view4.sendAccessibilityEvent(32);
    }
}
