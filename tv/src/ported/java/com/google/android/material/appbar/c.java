package com.google.android.material.appbar;

/** R8$$SyntheticClass */
public final class c implements android.view.View.OnUnhandledKeyEventListener {
    public final com.google.android.material.appbar.AppBarLayout$BaseBehavior a;
    public final android.view.View b;
    public final com.google.android.material.appbar.AppBarLayout c;

    public c(com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior, android.view.View view, com.google.android.material.appbar.AppBarLayout appBarLayout) {
        this.a = baseBehavior;
        this.b = view;
        this.c = appBarLayout;
    }

    public final boolean onUnhandledKeyEvent(android.view.View view, android.view.KeyEvent keyEvent) {
        com.google.android.material.appbar.AppBarLayout$BaseBehavior baseBehavior = this.a;
        android.view.View view2 = this.b;
        com.google.android.material.appbar.AppBarLayout appBarLayout = this.c;
        return com.google.android.material.appbar.AppBarLayout$BaseBehavior.a(baseBehavior, view2, appBarLayout, view, keyEvent);
    }
}
