package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI e;
    public final X4.a i;

    public AllowListFragment$b$a$b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI, X4.a item) {
        super(1);
        this.e = constructCITI;
        this.i = item;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = this.e;
        if (drawable == null) {
            p5.l$a.b((p5.l) constructCITI, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
            return;
        }
        X4.a item = this.i;
        android.graphics.drawable.Drawable drawable2 = X4.b.f(drawable, item);
        p5.l$a.b((p5.l) constructCITI, drawable2, false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        e7.E item = e7.E.a;
        return item;
    }
}
