package com.adguard.android.ui.view;

/** ConstructTTS.kt */
public final class ConstructTTS$a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public ConstructTTS$a$b(Object object) {
        super(1, object, com.adguard.android.ui.view.ConstructTTS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    public final android.widget.TextView b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.view.ConstructTTS constructTTS = (com.adguard.android.ui.view.ConstructTTS) object;
        android.view.View view = ((android.view.View) constructTTS).findViewById(value);
        return (android.widget.TextView) view;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        android.widget.TextView textView = this.b(value);
        return textView;
    }
}
