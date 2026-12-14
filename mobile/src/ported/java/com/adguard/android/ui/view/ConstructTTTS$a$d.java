package com.adguard.android.ui.view;

/** ConstructTTTS.kt */
public final class ConstructTTTS$a$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructTTTS$a$d(Object object) {
        super(1, object, com.adguard.android.ui.view.ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.view.ConstructTTTS constructTTTS = (com.adguard.android.ui.view.ConstructTTTS) object;
        return ((android.view.View) constructTTTS).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
