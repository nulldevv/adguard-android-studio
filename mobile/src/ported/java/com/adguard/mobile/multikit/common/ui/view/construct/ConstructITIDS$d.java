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
        u5.p item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.r(constructITIDS);
        if (item == null) {
            return;
        }
        p5.l$a.b((p5.l) item, drawable, false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        e7.E item = e7.E.a;
        return item;
    }
}
