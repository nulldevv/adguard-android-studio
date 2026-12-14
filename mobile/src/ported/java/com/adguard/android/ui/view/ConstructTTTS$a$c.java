package com.adguard.android.ui.view;

/** ConstructTTTS.kt */
public final class ConstructTTTS$a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructTTTS$a$c(Object object) {
        super(1, object, com.adguard.android.ui.view.ConstructTTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.widget.TextView b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.view.ConstructTTTS constructTTTS = (com.adguard.android.ui.view.ConstructTTTS) object;
        android.view.View view = ((android.view.View) constructTTTS).findViewById(value);
        return (android.widget.TextView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.widget.TextView textView = this.b(value);
        return textView;
    }
}
