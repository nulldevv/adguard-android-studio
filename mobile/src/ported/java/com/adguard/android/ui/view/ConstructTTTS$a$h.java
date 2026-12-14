package com.adguard.android.ui.view;

/** ConstructTTTS.kt */
public final class ConstructTTTS$a$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.view.ConstructTTTS e;

    public ConstructTTTS$a$h(com.adguard.android.ui.view.ConstructTTTS constructTTTS) {
        super(0);
        this.e = constructTTTS;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.view.ConstructTTTS constructTTTS = this.e;
        boolean flag = ((android.view.View) constructTTTS).isEnabled();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
