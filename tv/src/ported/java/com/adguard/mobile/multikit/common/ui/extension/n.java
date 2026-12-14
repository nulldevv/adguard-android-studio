package com.adguard.mobile.multikit.common.ui.extension;

/** R8$$SyntheticClass */
public final class n implements android.view.View.OnScrollChangeListener {
    public final android.widget.ScrollView a;
    public final android.view.View b;
    public final android.view.View c;

    public n(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        this.a = scrollView;
        this.b = view;
        this.c = view2;
    }

    public final void onScrollChange(android.view.View view, int value, int value2, int value3, int value4) {
        android.widget.ScrollView scrollView = this.a;
        android.view.View view2 = this.b;
        android.view.View view3 = this.c;
        com.adguard.mobile.multikit.common.ui.extension.o.c(scrollView, view2, view3, view, value, value2, value3, value4);
    }
}
