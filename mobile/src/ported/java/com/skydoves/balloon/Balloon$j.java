package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$j implements android.widget.PopupWindow.OnDismissListener {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$j(com.skydoves.balloon.Balloon balloon, z6.m item) {
        this.e = balloon;
    }

    public final void onDismiss() {
        com.skydoves.balloon.Balloon balloon = this.e;
        com.skydoves.balloon.Balloon.w(balloon);
        com.skydoves.balloon.Balloon balloon2 = this.e;
        balloon2.D();
    }
}
