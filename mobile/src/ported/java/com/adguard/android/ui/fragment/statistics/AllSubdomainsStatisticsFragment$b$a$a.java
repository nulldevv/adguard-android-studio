package com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt */
public final class AllSubdomainsStatisticsFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.lang.ref.WeakReference e;

    public AllSubdomainsStatisticsFragment$b$a$a(java.lang.ref.WeakReference weakReference) {
        super(1);
        this.e = weakReference;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        java.lang.ref.WeakReference weakReference = this.e;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object;
        if (constructITI == null) {
            return;
        }
        p5.l$a.b((p5.l) constructITI, drawable, false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        e7.E item = e7.E.a;
        return item;
    }
}
