package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.skydoves.balloon.Balloon e;

    public Balloon$f(com.skydoves.balloon.Balloon balloon) {
        super(0);
        this.e = balloon;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.skydoves.balloon.Balloon balloon = this.e;
        com.skydoves.balloon.Balloon$a item = com.skydoves.balloon.Balloon$a.Dismissed;
        com.skydoves.balloon.Balloon.t(balloon, item);
        com.skydoves.balloon.Balloon balloon2 = this.e;
        android.widget.PopupWindow popupWindow = com.skydoves.balloon.Balloon.k(balloon2);
        popupWindow.dismiss();
        com.skydoves.balloon.Balloon balloon3 = this.e;
        android.widget.PopupWindow popupWindow2 = com.skydoves.balloon.Balloon.p(balloon3);
        popupWindow2.dismiss();
        com.skydoves.balloon.Balloon balloon4 = this.e;
        android.os.Handler handler = com.skydoves.balloon.Balloon.o(balloon4);
        com.skydoves.balloon.Balloon balloon5 = this.e;
        z6.d item2 = com.skydoves.balloon.Balloon.g(balloon5);
        handler.removeCallbacks((Runnable) item2);
    }
}
