package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITS.kt */
public final class ConstructITS$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;

    public ConstructITS$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS) {
        super(1);
        this.e = constructITS;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        p4.p item = com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.n(constructITS);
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
