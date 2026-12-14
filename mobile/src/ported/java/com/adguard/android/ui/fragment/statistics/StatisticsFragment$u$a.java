package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$u$a extends kotlin.jvm.internal.r implements t7.a {
    public final android.widget.ImageView e;
    public final android.widget.ImageView i;

    public StatisticsFragment$u$a(android.widget.ImageView imageView, android.widget.ImageView imageView2) {
        super(0);
        this.e = imageView;
        this.i = imageView2;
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
            android.widget.ImageView imageView2 = this.i;
            if (imageView2 != null) {
                ((android.view.View) imageView2).setEnabled(true);
                return;
            }
            return;
        }
        android.widget.ImageView imageView3 = this.i;
        if (imageView3 != null) {
            ((android.view.View) imageView3).setEnabled(true);
            return;
        }
    }
}
