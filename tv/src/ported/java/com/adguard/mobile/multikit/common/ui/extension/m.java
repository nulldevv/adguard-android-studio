package com.adguard.mobile.multikit.common.ui.extension;

/** R8$$SyntheticClass */
public final class m implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    public final android.widget.ScrollView e;
    public final android.view.View i;
    public final android.view.View j;

    public m(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        this.e = scrollView;
        this.i = view;
        this.j = view2;
    }

    public final void onGlobalLayout() {
        android.widget.ScrollView scrollView = this.e;
        android.view.View view = this.i;
        android.view.View view2 = this.j;
        com.adguard.mobile.multikit.common.ui.extension.o.a(scrollView, view, view2);
    }
}
