package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$i$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.widget.ImageView e;

    public AppsManagementFragment$i$a(android.widget.ImageView imageView) {
        super(0);
        this.e = imageView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.widget.ImageView imageView = this.e;
        if (imageView != null) {
            ((android.view.View) imageView).setEnabled(true);
            return;
        }
    }
}
