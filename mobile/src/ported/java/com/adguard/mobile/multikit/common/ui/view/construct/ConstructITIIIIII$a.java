package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIIIIII.kt */
public final class ConstructITIIIIII$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIIIIII$a(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII constructITIIIIII = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIIIIII) object;
        return ((android.view.View) constructITIIIIII).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
