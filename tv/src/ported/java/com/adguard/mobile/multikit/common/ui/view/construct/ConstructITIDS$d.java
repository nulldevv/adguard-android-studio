package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDS.kt */
public final class ConstructITIDS$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS e;

    public ConstructITIDS$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS) {
        super(1);
        this.e = constructITIDS;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = this.e;
        p4.p item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.k(constructITIDS);
        if (item == null) {
            return;
        }
        j4.d$a.b((j4.d) item, drawable, false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        m6.E item = m6.E.a;
        return item;
    }
}
