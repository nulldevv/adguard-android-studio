package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$l$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.lang.ref.WeakReference e;

    public SubdomainStatisticsFragment$l$a$a(java.lang.ref.WeakReference weakReference) {
        super(1);
        this.e = weakReference;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        java.lang.ref.WeakReference weakReference = this.e;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        e7.E item = e7.E.a;
        return item;
    }
}
