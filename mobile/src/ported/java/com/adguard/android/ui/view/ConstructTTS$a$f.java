package com.adguard.android.ui.view;

/** ConstructTTS.kt */
public final class ConstructTTS$a$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.view.ConstructTTS e;

    public ConstructTTS$a$f(com.adguard.android.ui.view.ConstructTTS constructTTS) {
        super(0);
        this.e = constructTTS;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.view.ConstructTTS constructTTS = this.e;
        boolean flag = ((android.view.View) constructTTS).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
