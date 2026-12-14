package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITDS.kt */
public final class ConstructITDS$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS e;

    public ConstructITDS$c(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS) {
        super(1);
        this.e = constructITDS;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.e;
        u5.p item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.r(constructITDS);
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
