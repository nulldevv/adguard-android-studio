package com.adguard.android.ui.view;

/** ConstructTTS.kt */
public final class ConstructTTS$a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructTTS$a$c(Object object) {
        super(1, object, com.adguard.android.ui.view.ConstructTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.view.View b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.view.ConstructTTS constructTTS = (com.adguard.android.ui.view.ConstructTTS) object;
        return ((android.view.View) constructTTS).findViewById(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.View view = this.b(value);
        return view;
    }
}
