package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDIIIIII.kt */
public final class ConstructITIDIIIIII$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructITIDIIIIII$e(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII constructITIDIIIIII = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) object;
        return ((android.view.View) constructITIDIIIIII).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
